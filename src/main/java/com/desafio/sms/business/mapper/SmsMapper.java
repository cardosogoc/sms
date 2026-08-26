package com.desafio.sms.business.mapper;

import com.desafio.sms.business.record.SmsRecord;
import com.desafio.sms.infrastructure.entity.SmsEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SmsMapper {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "sentAt", target = "sentAt")
    SmsEntity paraSmsEntity(SmsRecord record);

    SmsRecord paraSmsRecord(SmsEntity entity);

    List<SmsEntity> paraListaSmsEntity(List<SmsRecord> records);

    List<SmsRecord> paraListaSmsRecord(List<SmsEntity> entities);
}
