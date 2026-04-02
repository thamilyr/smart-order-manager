package com.thamily.smart_order_manager.Controller;

import com.thamily.smart_order_manager.Domain.Order;
import com.thamily.smart_order_manager.Dto.OrderReponseDto;
import com.thamily.smart_order_manager.Dto.OrderRequestDto;
import com.thamily.smart_order_manager.Mapper.OrderMapper;
import com.thamily.smart_order_manager.Service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderReponseDto criar(@Valid @RequestBody OrderRequestDto dto) {
        Order order = OrderMapper.toEntity(dto);
        return OrderMapper.toDTO(service.criar(order));
    }

    @GetMapping
    public List<OrderReponseDto> listarTodos() {
        return service.buscarTodos()
                .stream()
                .map(OrderMapper::toDTO)
                .toList();
    }

    @GetMapping("/ordenados")
    public List<OrderReponseDto> listarOrdenados() {
        return service.buscarOrdenados()
                .stream()
                .map(OrderMapper::toDTO)
                .toList();
    }
}