package com.example.shopping.mapper;

import com.example.shopping.dto.OrderDTO;
import com.example.shopping.dto.OrderItemDTO;
import com.example.shopping.entity.Order;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    private final OrderItemMapper orderItemMapper;

    public OrderMapper(OrderItemMapper orderItemMapper) {
        this.orderItemMapper = orderItemMapper;
    }

    public OrderDTO toDTO(Order order) {
        if (order == null) {
            return null;
        }

        List<OrderItemDTO> items = order.getOrderItems() != null ?
                order.getOrderItems().stream()
                        .map(orderItemMapper::toDTO)
                        .collect(Collectors.toList()) : Collections.emptyList();

        return OrderDTO.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .customerPhone(order.getCustomerPhone())
                .customerAddress(order.getCustomerAddress())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .orderItems(items)
                .build();
    }
}
