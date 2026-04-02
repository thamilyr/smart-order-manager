package com.thamily.smart_order_manager.Repository;

import com.thamily.smart_order_manager.Domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}