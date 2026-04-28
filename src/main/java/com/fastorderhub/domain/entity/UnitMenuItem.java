package com.fastorderhub.domain.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "unit_menu_items", uniqueConstraints = {
        @UniqueConstraint(name = "uk_unit_product", columnNames = {"unit_id", "product_id"})
})
public class UnitMenuItem extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "unit_id")
    private Unit unit;

    @ManyToOne(optional = false) @JoinColumn(name = "product_id")
    private Product product;

    @Column(nullable = false)
    private boolean disponivel = true;

    @Column(precision = 10, scale = 2)
    private BigDecimal precoOverride;

    public Long getId() { return id; }
    public Unit getUnit() { return unit; }
    public void setUnit(Unit unit) { this.unit = unit; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    public BigDecimal getPrecoOverride() { return precoOverride; }
    public void setPrecoOverride(BigDecimal precoOverride) { this.precoOverride = precoOverride; }
}
