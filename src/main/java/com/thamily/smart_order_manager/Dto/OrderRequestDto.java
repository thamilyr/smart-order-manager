package com.thamily.smart_order_manager.Dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderRequestDto {

    @NotBlank(message = "Nome do cliente é obrigatório")
    private String customerName;

    @NotBlank(message = "Prioridade é obrigatória")
    @Pattern(regexp = "HIGH|MEDIUM|LOW", message = "Prioridade deve ser HIGH, MEDIUM ou LOW")
    private String priority;

    @NotBlank(message = "Categoria de tamanho é obrigatória")
    @Pattern(regexp = "SMALL|MEDIUM|LARGE", message = "Tamanho deve ser SMALL, MEDIUM ou LARGE")
    private String sizeCategory;

    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que 0")
    private BigDecimal value;

    @NotNull(message = "Data de expedição é obrigatória")
    @Future(message = "Data de expedição deve ser no futuro")
    private LocalDateTime dispatchWindow;

    public OrderRequestDto() {}

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getSizeCategory() { return sizeCategory; }
    public void setSizeCategory(String sizeCategory) { this.sizeCategory = sizeCategory; }

    public BigDecimal getValue() { return value; }
    public void setValue(BigDecimal value) { this.value = value; }

    public LocalDateTime getDispatchWindow() { return dispatchWindow; }
    public void setDispatchWindow(LocalDateTime dispatchWindow) { this.dispatchWindow = dispatchWindow; }
}