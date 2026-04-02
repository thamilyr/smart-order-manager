package com.thamily.smart_order_manager.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderReponseDto {
    private Long id;
    private String customerName;
    private String priority;
    private String sizeCategory;
    private BigDecimal value;
    private LocalDateTime dispatchWindow;
    private String status;
}