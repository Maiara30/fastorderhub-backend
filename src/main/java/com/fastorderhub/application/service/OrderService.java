package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.order.CreateOrderRequest;
import com.fastorderhub.api.dto.order.OrderItemRequest;
import com.fastorderhub.api.dto.order.OrderItemResponse;
import com.fastorderhub.api.dto.order.OrderResponse;
import com.fastorderhub.api.dto.order.UpdateOrderStatusRequest;
import com.fastorderhub.api.exception.ApiException;
import com.fastorderhub.domain.entity.Order;
import com.fastorderhub.domain.entity.OrderItem;
import com.fastorderhub.domain.enums.OrderChannel;
import com.fastorderhub.domain.enums.OrderStatus;
import com.fastorderhub.domain.repository.OrderRepository;
import com.fastorderhub.domain.repository.ProductRepository;
import com.fastorderhub.domain.repository.UnitMenuItemRepository;
import com.fastorderhub.domain.repository.UnitRepository;
import com.fastorderhub.domain.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final UnitRepository unitRepository;
    private final ProductRepository productRepository;
    private final UnitMenuItemRepository unitMenuItemRepository;
    private final InventoryService inventoryService;
    private final AuditService auditService;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        UnitRepository unitRepository,
                        ProductRepository productRepository,
                        UnitMenuItemRepository unitMenuItemRepository,
                        InventoryService inventoryService,
                        AuditService auditService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.unitRepository = unitRepository;
        this.productRepository = productRepository;
        this.unitMenuItemRepository = unitMenuItemRepository;
        this.inventoryService = inventoryService;
        this.auditService = auditService;
    }

    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        var customer = userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.UNAUTHORIZED,
                        "USUARIO_NAO_AUTENTICADO",
                        "Usuário não autenticado."
                ));

        var unit = unitRepository.findById(request.unidadeId())
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "UNIDADE_NAO_ENCONTRADA",
                        "Unidade não encontrada."
                ));

        Order order = new Order();
        order.setCustomer(customer);
        order.setUnit(unit);
        order.setCanalPedido(request.canalPedido());
        order.setFormaPagamento(request.formaPagamento());
        order.setStatus(OrderStatus.AGUARDANDO_PAGAMENTO);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest itemReq : request.itens()) {
            var product = productRepository.findById(itemReq.produtoId())
                    .orElseThrow(() -> new ApiException(
                            HttpStatus.NOT_FOUND,
                            "PRODUTO_NAO_ENCONTRADO",
                            "Produto não encontrado."
                    ));

            var menuItem = unitMenuItemRepository.findByUnitIdAndProductId(unit.getId(), product.getId())
                    .orElseThrow(() -> new ApiException(
                            HttpStatus.NOT_FOUND,
                            "PRODUTO_FORA_DO_CARDAPIO",
                            "Produto indisponível para a unidade."
                    ));

            if (!menuItem.isDisponivel()) {
                throw new ApiException(
                        HttpStatus.CONFLICT,
                        "PRODUTO_INDISPONIVEL",
                        "Produto indisponível para venda na unidade."
                );
            }

            inventoryService.baixarEstoque(
                    unit.getId(),
                    product.getId(),
                    itemReq.quantidade(),
                    "Baixa por criação do pedido"
            );

            BigDecimal preco = menuItem.getPrecoOverride() != null
                    ? menuItem.getPrecoOverride()
                    : product.getPrecoBase();

            BigDecimal subtotal = preco.multiply(BigDecimal.valueOf(itemReq.quantidade()));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantidade(itemReq.quantidade());
            item.setPrecoUnitario(preco);
            item.setSubtotal(subtotal);

            order.addItem(item);
            total = total.add(subtotal);
        }

        order.setTotal(total);
        orderRepository.save(order);

        auditService.registrar(
                "CRIAR_PEDIDO",
                "ORDER",
                order.getId().toString(),
                "Pedido criado no canal " + order.getCanalPedido()
        );

        return toResponse(order);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> listOrders(String canalPedido, String status) {
        List<Order> orders;

        if (canalPedido != null && status != null) {
            orders = orderRepository.findByCanalPedidoAndStatusWithItens(
                    Enum.valueOf(OrderChannel.class, canalPedido),
                    Enum.valueOf(OrderStatus.class, status)
            );
        } else if (canalPedido != null) {
            orders = orderRepository.findByCanalPedidoWithItens(
                    Enum.valueOf(OrderChannel.class, canalPedido)
            );
        } else if (status != null) {
            orders = orderRepository.findByStatusWithItens(
                    Enum.valueOf(OrderStatus.class, status)
            );
        } else {
            orders = orderRepository.findAllWithItens();
        }

        return orders.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        return toResponse(orderRepository.findByIdWithItens(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "PEDIDO_NAO_ENCONTRADO",
                        "Pedido não encontrado."
                )));
    }

    @Transactional
    public OrderResponse updateStatus(Long id, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findByIdWithItens(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "PEDIDO_NAO_ENCONTRADO",
                        "Pedido não encontrado."
                ));

        validarTransicao(order.getStatus(), request.status());

        order.setStatus(request.status());
        orderRepository.save(order);

        auditService.registrar(
                "ATUALIZAR_STATUS_PEDIDO",
                "ORDER",
                order.getId().toString(),
                "Novo status: " + request.status().name()
        );

        return toResponse(order);
    }

    private void validarTransicao(OrderStatus atual, OrderStatus novo) {
        boolean valida =
                (atual == OrderStatus.PAGO && novo == OrderStatus.EM_PREPARO) ||
                (atual == OrderStatus.EM_PREPARO && novo == OrderStatus.PRONTO) ||
                (atual == OrderStatus.PRONTO && novo == OrderStatus.ENTREGUE) ||
                (atual == OrderStatus.AGUARDANDO_PAGAMENTO && novo == OrderStatus.CANCELADO) ||
                (atual == OrderStatus.PAGAMENTO_RECUSADO && novo == OrderStatus.CANCELADO);

        if (!valida) {
            throw new ApiException(
                    HttpStatus.CONFLICT,
                    "TRANSICAO_STATUS_INVALIDA",
                    "Transição de status inválida para o pedido."
            );
        }
    }

    @Transactional(readOnly = true)
    public Order getEntityById(Long id) {
        return orderRepository.findByIdWithItens(id)
                .orElseThrow(() -> new ApiException(
                        HttpStatus.NOT_FOUND,
                        "PEDIDO_NAO_ENCONTRADO",
                        "Pedido não encontrado."
                ));
    }

    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getUnit().getId(),
                order.getCustomer().getId(),
                order.getCanalPedido().name(),
                order.getStatus().name(),
                order.getFormaPagamento().name(),
                order.getTotal(),
                order.getItens().stream()
                        .map(i -> new OrderItemResponse(
                                i.getProduct().getId(),
                                i.getProduct().getNome(),
                                i.getQuantidade(),
                                i.getPrecoUnitario(),
                                i.getSubtotal()
                        ))
                        .toList(),
                order.getCreatedAt()
        );
    }
}