package com.desafio.sms.infrastructure.repository;

import com.desafio.sms.infrastructure.entity.SmsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SmsRepository extends JpaRepository<SmsEntity, Long> {

    List<SmsEntity> findBySentAtBetween(
            LocalDateTime inicio,
            LocalDateTime fim
    );
}
