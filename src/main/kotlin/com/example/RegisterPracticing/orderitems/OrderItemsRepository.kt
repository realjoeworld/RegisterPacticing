package com.example.RegisterPracticing.orderitems

import org.springframework.data.jpa.repository.JpaRepository

interface OrderItemsRepository : JpaRepository<OrderItems, Long> {
}