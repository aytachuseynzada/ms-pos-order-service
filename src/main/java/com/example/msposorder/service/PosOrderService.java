package com.example.msposorder.service;

import com.example.msposorder.dao.PosOrderRepository;
import com.example.msposorder.dto.PosOrderRequestDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import static com.example.msposorder.mapper.PosOrderMapper.mapToOrderEntity;

@Service
@RequiredArgsConstructor
@Slf4j
public class PosOrderService {
    private final PosOrderRepository posOrderRepository;
    private final AmqpTemplate amqpTemplate;
    private final ObjectMapper objectMapper;

    public void createPosOrder(PosOrderRequestDto dto) {
        log.info("Action.createPosOrder.start");
        posOrderRepository.addPosOrder(mapToOrderEntity(dto));
        amqpTemplate.convertAndSend("sms.queue", objectMapper.writeValueAsString(dto));
        log.info("Action.createPosOrder.end");
    }
}
