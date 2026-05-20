package com.wtc.crmbackend.repository;

import com.wtc.crmbackend.model.Client;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClientRepository extends MongoRepository<Client, String> {
}