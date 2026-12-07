package com.example.RegisterPracticing.order

import com.example.RegisterPracticing.cafeteria.CafeteriaService
import com.example.RegisterPracticing.cafeteria.repository.CafeteriaRepository
import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import com.example.RegisterPracticing.order.orderDto.OrderRequest
import com.example.RegisterPracticing.stock.StockService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.transaction.annotation.Transactional

class OrderService(
    private val orderRepository: OrderRepository,
    private val cafeteriaService: CafeteriaService,
    private val stockService: StockService

    ) {


    fun getOrderById(id : Long) : ResponseEntity<Order> {
       val order = orderRepository.findById(id).orElseThrow({
            ResourceNotFoundException("Order not found")
        })

        return ResponseEntity.ok(order)
    }

    fun deleteOrder(id : Long) : ResponseEntity<Void> {

       val order = orderRepository.findById(id).orElseThrow({
            ResourceNotFoundException("Order not found")
        })

        orderRepository.delete(order)

        return ResponseEntity.noContent().build()

    }

    fun getAllOrders() : ResponseEntity<List<Order>> {
        return ResponseEntity.ok(orderRepository.findAll())
    }



}