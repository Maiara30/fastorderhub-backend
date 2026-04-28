package com.fastorderhub.domain.entity;

import com.fastorderhub.domain.enums.StockMovementType;
import jakarta.persistence.*;

@Entity
@Table(name = "stock_movements")
public class StockMovement extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "inventory_id")
    private Inventory inventory;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StockMovementType tipo;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false, length = 255)
    private String motivo;

    public Long getId() { return id; }
    public Inventory getInventory() { return inventory; }
    public void setInventory(Inventory inventory) { this.inventory = inventory; }
    public StockMovementType getTipo() { return tipo; }
    public void setTipo(StockMovementType tipo) { this.tipo = tipo; }
    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}
