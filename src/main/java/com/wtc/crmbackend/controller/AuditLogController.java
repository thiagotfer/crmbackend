package com.wtc.crmbackend.controller;

import com.wtc.crmbackend.model.AuditLog;
import com.wtc.crmbackend.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuditLogController {

    private final AuditLogRepository repository;

    @GetMapping
    public List<AuditLog> getAll() {
        return repository.findAll();
    }
}