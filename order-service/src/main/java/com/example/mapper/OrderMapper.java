package com.example.mapper;

import com.example.dto.response_dto.OrderResponseDTO;
import com.example.entity.Order;
import com.example.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);

    @Mappings({
            @Mapping(source = "id", target = "orderItemId"),
            @Mapping(source = "productId", target = "productId"),
            @Mapping(source = "quantity", target = "quantity")
    })
    OrderResponseDTO.OrderItemResponseDTO toOrderItemResponseDTO(OrderItem orderItem);

    @Mappings({
            @Mapping(source = "id", target = "orderId"),
            @Mapping(source = "username", target = "username"),
            @Mapping(source = "orderDate", target = "orderDate"),
            @Mapping(source = "status", target = "status"),
            @Mapping(source = "location", target = "location"),
            @Mapping(source = "orderItems", target = "orderItem")
    })
    OrderResponseDTO toOrderResponseDTO(Order order);
}