package com.example.msposorder.dao;

import com.example.msposorder.dao.entity.PosOrderEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class PosOrderRepository {
    List<PosOrderEntity> orders = new ArrayList<>();

    public void addPosOrder(PosOrderEntity posOrderEntity) {
        orders.add(posOrderEntity);
    }
}
