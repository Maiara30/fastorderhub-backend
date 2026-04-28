package com.fastorderhub.domain.entity;

import com.fastorderhub.domain.enums.LoyaltyConsentStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "customer_loyalty")
public class CustomerLoyalty extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false) @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private LoyaltyConsentStatus consentimento;

    @Column(nullable = false)
    private Integer saldoPontos = 0;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public LoyaltyConsentStatus getConsentimento() { return consentimento; }
    public void setConsentimento(LoyaltyConsentStatus consentimento) { this.consentimento = consentimento; }
    public Integer getSaldoPontos() { return saldoPontos; }
    public void setSaldoPontos(Integer saldoPontos) { this.saldoPontos = saldoPontos; }
}
