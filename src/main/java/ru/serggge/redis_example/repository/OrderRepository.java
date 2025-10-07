package ru.serggge.redis_example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.serggge.redis_example.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
