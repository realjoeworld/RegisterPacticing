package com.example.RegisterPracticing.order

import com.example.RegisterPracticing.order.orderDto.OrderRequest
import com.example.RegisterPracticing.order.orderDto.OrderResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.Authentication
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService,
) {

    @PostMapping
    fun createOrder(
        @Valid @RequestBody order: OrderRequest,
        authentication: Authentication) : ResponseEntity<OrderResponse> {

        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.placeAnOrder(order, authentication.name))
    }


}