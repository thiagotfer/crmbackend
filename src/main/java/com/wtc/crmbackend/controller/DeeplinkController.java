package com.wtc.crmbackend.controller;

import com.wtc.crmbackend.model.AuditLog;
import com.wtc.crmbackend.model.Deeplink;
import com.wtc.crmbackend.repository.AuditLogRepository;
import com.wtc.crmbackend.repository.DeeplinkRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/deeplinks")
@CrossOrigin("*")
public class DeeplinkController {

    private final DeeplinkRepository repository;
    private final AuditLogRepository auditLogRepository;

    public DeeplinkController(
            DeeplinkRepository repository,
            AuditLogRepository auditLogRepository
    ) {
        this.repository = repository;
        this.auditLogRepository = auditLogRepository;
    }

    @GetMapping
    public List<Deeplink> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Deeplink create(
            @RequestBody Deeplink deeplink,
            HttpServletRequest request
    ) {
        String code = UUID.randomUUID().toString().substring(0, 8);

        deeplink.setCode(code);

        String targetType = deeplink.getTargetType() == null
                ? "conversation"
                : deeplink.getTargetType().toLowerCase();

        deeplink.setUrl("wtcapp://" + targetType + "/" + deeplink.getTargetId());

        Deeplink saved = repository.save(deeplink);

        AuditLog log = new AuditLog();
        log.setAction("DEEPLINK_CREATED");
        log.setRoute("/deeplinks");
        log.setMethod("POST");
        log.setIp(request.getRemoteAddr());
        log.setBody("Deeplink criado: " + saved.getUrl());
        log.setCreatedAt(LocalDateTime.now());

        auditLogRepository.save(log);

        return saved;
    }

    @GetMapping("/{code}")
    public Deeplink getByCode(@PathVariable String code) {
        return repository.findByCode(code).orElse(null);
    }
}