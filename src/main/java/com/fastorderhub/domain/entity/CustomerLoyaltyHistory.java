package com.fastorderhub.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_loyalty_history")
public class CustomerLoyaltyHistory extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false) @JoinColumn(name = "customer_loyalty_id")
    private CustomerLoyalty customerLoyalty;

    @Column(nullable = false)
    private Integer pontos;

    @Column(nullable = false, length = 255)
    private String descricao;

    public Long getId() { return id; }
    public CustomerLoyalty getCustomerLoyalty() { return customerLoyalty; }
    public void setCustomerLoyalty(CustomerLoyalty customerLoyalty) { this.customerLoyalty = customerLoyalty; }
    public Integer getPontos() { return pontos; }
    public void setPontos(Integer pontos) { this.pontos = pontos; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
