package com.example.msposorder.controller;

import com.example.msposorder.dto.PosOrderRequestDto;
import com.example.msposorder.service.PosOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/pos/orders")
@RequiredArgsConstructor
public class PosOrderController {
    private final PosOrderService posOrderService;
    @PostMapping
    @ResponseStatus(CREATED)
    public void createPosOrder(@RequestBody PosOrderRequestDto dto) {
        posOrderService.createPosOrder(dto);
    }
}
