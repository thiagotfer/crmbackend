package com.wtc.crmbackend.repository;

import com.wtc.crmbackend.model.MediaFile;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MediaFileRepository extends MongoRepository<MediaFile, String> {
}