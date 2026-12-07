package com.example.RegisterPracticing.order.orderDto

import com.example.RegisterPracticing.orderitems.OrderItemRequest.CreateOrderItemRequest

class OrderRequest(
    val cafeteriaId : Long,
    val items : List<CreateOrderItemRequest>
) {
}