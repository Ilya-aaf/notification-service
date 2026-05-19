package com.itm.space.ilyaaaf.notificationservice.repository;

import com.itm.space.ilyaaaf.notificationservice.model.entity.EmailInbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmailInboxRepository extends JpaRepository<EmailInbox, UUID> {
    boolean existsByKeyAndValue(String key, String value);
}
