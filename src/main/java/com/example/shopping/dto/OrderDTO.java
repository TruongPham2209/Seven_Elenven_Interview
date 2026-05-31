package com.example.shopping.dto;

import com.example.shopping.entity.OrderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDTO {

    private Long id;

    @NotBlank(message = "Customer name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String customerName;

    @NotBlank(message = "Phone number is required")
    @Size(max = 20, message = "Phone must be less than 20 characters")
    private String customerPhone;

    @NotBlank(message = "Shipping address is required")
    @Size(max = 255, message = "Address must be less than 255 characters")
    private String customerAddress;

    private BigDecimal totalAmount;

    private OrderStatus status;

    private LocalDateTime createdAt;

    private List<OrderItemDTO> orderItems;
}
