package com.example.msposorder.mapper;

import com.example.msposorder.dao.entity.PosOrderEntity;
import com.example.msposorder.dto.PosOrderRequestDto;

public class PosOrderMapper {
    public static PosOrderEntity mapToOrderEntity(PosOrderRequestDto dto) {
        return PosOrderEntity.builder()
                .pos_type(dto.getPosType().name())
                .customer_name(dto.getCustomerName())
                .pos_count(dto.getPosCount())
                .customer_phone_number(dto.getCustomerPhoneNumber())
                .build();
    }
}
