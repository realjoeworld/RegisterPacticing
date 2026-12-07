package com.example.RegisterPracticing.order.orderDto

import com.example.RegisterPracticing.orderitems.OrderItemRequest.CreateOrderItemRequest
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

data class OrderRequest(
    @field:NotNull("Stock Id Must Not Be Null")
    @field:Positive
    val cafeteriaId : Long,
    @field:Valid
    @field:NotEmpty
    val items : List<CreateOrderItemRequest>
)