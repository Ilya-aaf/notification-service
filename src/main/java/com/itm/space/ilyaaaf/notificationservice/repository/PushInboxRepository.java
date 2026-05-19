package com.itm.space.ilyaaaf.notificationservice.repository;

import com.itm.space.ilyaaaf.notificationservice.model.entity.PushInbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PushInboxRepository extends JpaRepository<PushInbox, UUID> {
    boolean existsByKeyAndValue(String key, String value);
}