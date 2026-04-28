package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.order.CreateOrderRequest;
import com.fastorderhub.api.dto.order.OrderResponse;
import com.fastorderhub.api.dto.order.UpdateOrderStatusRequest;
import com.fastorderhub.application.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')")
    public OrderResponse create(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','GERENTE','ATENDENTE','COZINHA')")
    public List<OrderResponse> list(
            @RequestParam(name = "canalPedido", required = false) String canalPedido,
            @RequestParam(name = "status", required = false) String status) {
        return orderService.listOrders(canalPedido, status);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','GERENTE','ATENDENTE','COZINHA','CLIENTE')")
    public OrderResponse getById(@PathVariable("id") Long id) {
        return orderService.getById(id);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','GERENTE','ATENDENTE','COZINHA')")
    public OrderResponse updateStatus(@PathVariable("id") Long id,
                                      @Valid @RequestBody UpdateOrderStatusRequest request) {
        return orderService.updateStatus(id, request);
    }
}