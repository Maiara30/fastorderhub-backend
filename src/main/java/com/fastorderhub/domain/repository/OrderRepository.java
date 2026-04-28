package com.fastorderhub.domain.repository;

import java.util.List;
import java.util.Optional;

import com.fastorderhub.domain.entity.Order;
import com.fastorderhub.domain.enums.OrderChannel;
import com.fastorderhub.domain.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCanalPedidoAndStatus(OrderChannel canalPedido, OrderStatus status);

    List<Order> findByCanalPedido(OrderChannel canalPedido);

    List<Order> findByStatus(OrderStatus status);

    @Query("""
        select distinct o
        from Order o
        left join fetch o.itens i
        left join fetch i.product
        where o.id = :id
    """)
    Optional<Order> findByIdWithItens(@Param("id") Long id);

    @Query("""
        select distinct o
        from Order o
        left join fetch o.itens i
        left join fetch i.product
    """)
    List<Order> findAllWithItens();

    @Query("""
        select distinct o
        from Order o
        left join fetch o.itens i
        left join fetch i.product
        where o.canalPedido = :canalPedido
    """)
    List<Order> findByCanalPedidoWithItens(@Param("canalPedido") OrderChannel canalPedido);

    @Query("""
        select distinct o
        from Order o
        left join fetch o.itens i
        left join fetch i.product
        where o.status = :status
    """)
    List<Order> findByStatusWithItens(@Param("status") OrderStatus status);

    @Query("""
        select distinct o
        from Order o
        left join fetch o.itens i
        left join fetch i.product
        where o.canalPedido = :canalPedido
          and o.status = :status
    """)
    List<Order> findByCanalPedidoAndStatusWithItens(@Param("canalPedido") OrderChannel canalPedido,
                                                    @Param("status") OrderStatus status);
}