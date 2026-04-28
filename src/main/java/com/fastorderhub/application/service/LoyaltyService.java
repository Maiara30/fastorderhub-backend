package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.loyalty.LoyaltyConsentRequest;
import com.fastorderhub.api.dto.loyalty.LoyaltyResponse;
import com.fastorderhub.api.exception.ApiException;
import com.fastorderhub.domain.entity.CustomerLoyalty;
import com.fastorderhub.domain.entity.CustomerLoyaltyHistory;
import com.fastorderhub.domain.enums.LoyaltyConsentStatus;
import com.fastorderhub.domain.repository.CustomerLoyaltyHistoryRepository;
import com.fastorderhub.domain.repository.CustomerLoyaltyRepository;
import com.fastorderhub.domain.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoyaltyService {

    private final CustomerLoyaltyRepository customerLoyaltyRepository;
    private final CustomerLoyaltyHistoryRepository historyRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;

    public LoyaltyService(CustomerLoyaltyRepository customerLoyaltyRepository,
                          CustomerLoyaltyHistoryRepository historyRepository,
                          UserRepository userRepository,
                          AuditService auditService) {
        this.customerLoyaltyRepository = customerLoyaltyRepository;
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    @Transactional
    public LoyaltyResponse upsertConsent(Long userId, LoyaltyConsentRequest request) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "USUARIO_NAO_ENCONTRADO", "Usuário não encontrado."));

        var loyalty = customerLoyaltyRepository.findByUserId(userId).orElseGet(() -> {
            CustomerLoyalty cl = new CustomerLoyalty();
            cl.setUser(user);
            cl.setSaldoPontos(0);
            cl.setConsentimento(LoyaltyConsentStatus.RECUSADO);
            return cl;
        });

        loyalty.setConsentimento(request.consentimento());
        customerLoyaltyRepository.save(loyalty);
        auditService.registrar("ATUALIZAR_CONSENTIMENTO", "LOYALTY", loyalty.getId() == null ? "novo" : loyalty.getId().toString(), request.consentimento().name());
        return new LoyaltyResponse(userId, loyalty.getConsentimento().name(), loyalty.getSaldoPontos());
    }

    public LoyaltyResponse getByUser(Long userId) {
        var loyalty = customerLoyaltyRepository.findByUserId(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "FIDELIDADE_NAO_ENCONTRADA", "Conta de fidelidade não encontrada para o usuário."));
        return new LoyaltyResponse(userId, loyalty.getConsentimento().name(), loyalty.getSaldoPontos());
    }

    @Transactional
    public void creditarPontos(Long userId, int pontos, String descricao) {
        var loyalty = customerLoyaltyRepository.findByUserId(userId).orElse(null);
        if (loyalty == null || loyalty.getConsentimento() != LoyaltyConsentStatus.ACEITO) {
            return;
        }
        loyalty.setSaldoPontos(loyalty.getSaldoPontos() + pontos);
        customerLoyaltyRepository.save(loyalty);

        CustomerLoyaltyHistory history = new CustomerLoyaltyHistory();
        history.setCustomerLoyalty(loyalty);
        history.setPontos(pontos);
        history.setDescricao(descricao);
        historyRepository.save(history);
    }
}
