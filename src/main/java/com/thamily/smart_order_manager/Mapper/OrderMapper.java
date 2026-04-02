package com.thamily.smart_order_manager.Mapper;

import com.thamily.smart_order_manager.Domain.Order;
import com.thamily.smart_order_manager.Dto.OrderReponseDto;
import com.thamily.smart_order_manager.Dto.OrderRequestDto;

public class OrderMapper {

    public static Order toEntity(OrderRequestDto dto) {
        Order order = new Order();
        order.setCustomerName(dto.getCustomerName());
        order.setPriority(dto.getPriority());
        order.setSizeCategory(dto.getSizeCategory());
        order.setOrderValue(dto.getValue());  // ← MUDOU
        order.setDispatchWindow(dto.getDispatchWindow());
        return order;
    }

    public static OrderReponseDto toDTO(Order order) {
        return new OrderReponseDto(
                order.getId(),
                order.getCustomerName(),
                order.getPriority(),
                order.getSizeCategory(),
                order.getOrderValue(),  // ← MUDOU
                order.getDispatchWindow(),
                order.getStatus()
        );
    }
}