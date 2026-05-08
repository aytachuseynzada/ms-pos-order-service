package com.example.msposorder.dto;

import com.example.msposorder.enums.PosType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PosOrderRequestDto {
    private Integer posCount;
    private PosType posType;
    private String customerName;
    private String customerPhoneNumber;
}
