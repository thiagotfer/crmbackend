package com.wtc.crmbackend.repository;

import com.wtc.crmbackend.model.Conversation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ConversationRepository extends MongoRepository<Conversation, String> {
    Optional<Conversation> findByClientId(String clientId);
}