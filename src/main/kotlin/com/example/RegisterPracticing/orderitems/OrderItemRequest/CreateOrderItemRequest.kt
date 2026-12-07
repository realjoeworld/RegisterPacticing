package com.example.RegisterPracticing.orderitems.OrderItemRequest

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

class CreateOrderItemRequest(
    @field:NotNull("Stock Id Must Not Be Null")
    @field:Positive
    val stockId : Long,
    @field:Min(1)
    val quantity : Int
)