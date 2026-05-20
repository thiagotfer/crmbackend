package com.wtc.crmbackend.repository;

import com.wtc.crmbackend.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
}