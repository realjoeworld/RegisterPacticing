package com.example.RegisterPracticing.orderitems

import org.springframework.data.jpa.repository.JpaRepository

interface OrderItemsRepository : JpaRepository<OrderItems, Long> {
    fun findAllByOrder_Id(orderId: Long): List<OrderItems>
}