package com.desafio.sms.business.record;

import com.desafio.sms.infrastructure.enums.StatusSms;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record SmsRecord(Long id,
                        String phoneNumber,
                        StatusSms status,
                        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                        LocalDateTime sentAt) {
}
