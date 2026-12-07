package com.example.RegisterPracticing.order.orderDto

import java.math.BigDecimal

class OrderResponse(
    val orderId : Long,
    val customerName: String,
    val totalPrice: BigDecimal,
    val items : Map<String, Int>
) {
}