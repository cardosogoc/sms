package com.desafio.sms.controller;

import com.desafio.sms.business.record.SmsRecord;
import com.desafio.sms.business.service.SmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/sms")
public class SmsController {

    private final SmsService service;

    @PostMapping
    public ResponseEntity<SmsRecord> enviaSms(@RequestBody SmsRecord record){
        return ResponseEntity.ok(service.enviaSms(record));
    }

    @GetMapping
    public ResponseEntity<List<SmsRecord>> buscarSms(){
        return ResponseEntity.ok(service.buscaSms());
    }
}
