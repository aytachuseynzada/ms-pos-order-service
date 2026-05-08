package com.example.msposorder.dao.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class PosOrderEntity {
    private Integer pos_count;
    private String pos_type;
    private String customer_name;
    private String customer_phone_number;

    @Override
    public String toString() {
        return "PosOrderEntity{" +
                "pos_count=" + pos_count +
                ", pos_type='" + pos_type + '\'' +
                ", customer_name='" + customer_name + '\'' +
                ", customer_phone_number='" + customer_phone_number + '\'' +
                '}';
    }
}
