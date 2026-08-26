package com.desafio.sms.business.service;

import com.desafio.sms.business.mapper.SmsMapper;
import com.desafio.sms.business.record.SmsRecord;
import com.desafio.sms.infrastructure.entity.SmsEntity;
import com.desafio.sms.infrastructure.enums.StatusSms;
import com.desafio.sms.infrastructure.exceptions.ResourceNotFoundException;
import com.desafio.sms.infrastructure.repository.SmsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmsService {

    private final SmsRepository repository;
    private final SmsMapper mapper;

    public SmsRecord enviaSms(SmsRecord record){
        StatusSms status = StatusSms.ENVIADO;

        if (record.phoneNumber() == null || record.phoneNumber().isBlank()) {
            status = StatusSms.ERRO_DE_ENVIO;
        }

        SmsRecord recordFinal = new SmsRecord(
                null, record.phoneNumber(), status, LocalDateTime.now()
        );

        SmsEntity entity =mapper.paraSmsEntity(recordFinal);
        return mapper.paraSmsRecord(repository.save(entity));
    }

    public List<SmsRecord> buscaSms() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime limite = agora.minusHours(24);

        List<SmsEntity> sms = repository.findBySentAtBetween(limite, agora);

        if (sms.isEmpty()) {
            throw new ResourceNotFoundException("Nenhum SMS encontrado no período de 24 horas");
        }

        sms.forEach(entity -> {
            if (entity.getStatus() == StatusSms.ENVIADO) {
                entity.setStatus(StatusSms.RECEBIDO);
            }
        });

        repository.saveAll(sms);

        return mapper.paraListaSmsRecord(sms);
    }
}
