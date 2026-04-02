package com.thamily.smart_order_manager.Service;

import com.thamily.smart_order_manager.Domain.Order;
import com.thamily.smart_order_manager.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository repository;

    public Order criar(Order order) {
        order.setStatus("PENDENTE");
        order.setCreatedAt(LocalDateTime.now());
        return repository.save(order);
    }

    @Transactional(readOnly = true)
    public List<Order> buscarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Order> buscarOrdenados() {
        return repository.findAll()
                .stream()
                .sorted(Comparator.comparing(this::calcularPontuacao).reversed())
                .toList();
    }

    private double calcularPontuacao(Order order) {
        double pontuacaoPrioridade = switch (order.getPriority()) {
            case "HIGH" -> 3.0;
            case "MEDIUM" -> 2.0;
            default -> 1.0;
        };

        double pontuacaoTamanho = switch (order.getSizeCategory()) {
            case "SMALL" -> 1.0;
            case "MEDIUM" -> 2.0;
            default -> 3.0;
        };

        double pontuacaoValor = order.getOrderValue() != null
                ? order.getOrderValue().doubleValue() / 100
                : 0;

        double pontuacaoTempo = 0;
        if (order.getDispatchWindow() != null) {
            long minutos = Duration.between(LocalDateTime.now(), order.getDispatchWindow()).toMinutes();
            pontuacaoTempo = Math.max(0, 100 - minutos);
        }

        return pontuacaoPrioridade + pontuacaoTamanho + pontuacaoValor + pontuacaoTempo;
    }
}