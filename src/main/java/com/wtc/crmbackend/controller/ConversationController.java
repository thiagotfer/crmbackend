package com.wtc.crmbackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wtc.crmbackend.model.AuditLog;
import com.wtc.crmbackend.model.Conversation;
import com.wtc.crmbackend.repository.AuditLogRepository;
import com.wtc.crmbackend.repository.ConversationRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/conversations")
@CrossOrigin("*")
public class ConversationController {

    private final ConversationRepository repository;
    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ConversationController(
            ConversationRepository repository,
            AuditLogRepository auditLogRepository
    ) {
        this.repository = repository;
        this.auditLogRepository = auditLogRepository;
    }

    @GetMapping
    public List<Conversation> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Conversation create(@RequestBody Conversation conversation, HttpServletRequest request) throws Exception {
        if (conversation.getStatus() == null || conversation.getStatus().isBlank()) {
            conversation.setStatus("OPEN");
        }

        Conversation saved = repository.findByClientId(conversation.getClientId())
                .orElseGet(() -> repository.save(conversation));

        AuditLog log = new AuditLog();
        log.setAction("CONVERSATION_CREATED_OR_REUSED");
        log.setRoute("/conversations");
        log.setMethod("POST");
        log.setIp(request.getRemoteAddr());
        log.setBody(objectMapper.writeValueAsString(saved));
        log.setCreatedAt(LocalDateTime.now());

        auditLogRepository.save(log);

        return saved;
    }
}