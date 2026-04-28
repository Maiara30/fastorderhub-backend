package com.fastorderhub.application.service;

import com.fastorderhub.domain.entity.AuditLog;
import com.fastorderhub.domain.repository.AuditLogRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void registrar(String acao, String entidade, String entidadeId, String detalhes) {
        String actor = "sistema";
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getName() != null) {
            actor = auth.getName();
        }
        AuditLog log = new AuditLog();
        log.setActorEmail(actor);
        log.setAcao(acao);
        log.setEntidade(entidade);
        log.setEntidadeId(entidadeId);
        log.setDetalhes(detalhes);
        auditLogRepository.save(log);
    }
}
