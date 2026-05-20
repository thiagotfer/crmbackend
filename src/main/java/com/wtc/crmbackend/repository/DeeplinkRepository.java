package com.wtc.crmbackend.repository;

import com.wtc.crmbackend.model.Deeplink;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface DeeplinkRepository extends MongoRepository<Deeplink, String> {
    Optional<Deeplink> findByCode(String code);
}