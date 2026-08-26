package com.desafio.sms.infrastructure.entity;

import com.desafio.sms.infrastructure.enums.StatusSms;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "sms")
@Entity
public class SmsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "phone_number", length = 100)
    private String phoneNumber;

    @Column(name = "status", length = 50)
    private StatusSms status;

    @Column(name = "sentAt")
    private LocalDateTime sentAt;
}
