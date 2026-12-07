package com.example.RegisterPracticing.order

import com.example.RegisterPracticing.cafeteria.CafeteriaService
import com.example.RegisterPracticing.exceptions.InsufficientStockException
import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import com.example.RegisterPracticing.order.orderDto.OrderRequest
import com.example.RegisterPracticing.order.orderDto.OrderResponse
import com.example.RegisterPracticing.orderitems.OrderItems
import com.example.RegisterPracticing.orderitems.OrderItemsRepository
import com.example.RegisterPracticing.person.repository.PersonRepository
import com.example.RegisterPracticing.stock.StockService
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.RequestBody
import java.math.BigDecimal
import java.time.Instant

@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val cafeteriaService: CafeteriaService,
    private val stockService: StockService,
    private val personRepository: PersonRepository,
    private val orderItemsRepository: OrderItemsRepository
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

    @Transactional
    fun placeAnOrder(@RequestBody orderRequest: OrderRequest, email : String) : OrderResponse {

        val Customer = personRepository.findByEmail(email) ?: throw ResourceNotFoundException("Customer not found")

        if(Customer.role.roleName != "CUSTOMER") throw IllegalArgumentException("Only Customers Are Allowed To Place Orders")

        val cafeteria = cafeteriaService.findCafeteriaById(orderRequest.cafeteriaId) ?: throw ResourceNotFoundException("Cafeteria not found")

        val order = Order(
            customer = Customer,
            cafeteria = cafeteria,
            createdAt = Instant.now(),
            totalPrice = BigDecimal.ZERO,
            status = "PENDING"
        )

        val savedOrder = orderRepository.save(order)

        val orderId = checkNotNull(savedOrder.id)

        var totalPrice = BigDecimal.ZERO

        val items = mutableMapOf<String, Int>()

        for(itemRequest in orderRequest.items) {
            val stock = stockService.findStockById(itemRequest.stockId)

            if(stock.cafeteria.id != orderRequest.cafeteriaId) {
                throw IllegalArgumentException("This Stock Don't Belong To The Cafeteria With Id: ${orderRequest.cafeteriaId}")
            }

            if(stock.quantity < itemRequest.quantity) {

                throw InsufficientStockException(
                    "Requested ${itemRequest.quantity} ${stock.item.name}, but only ${stock.quantity} available."
                )

            }
            else {
                stock.quantity -= itemRequest.quantity

                var orderItem = OrderItems(
                    order = order,
                    unitPrice = stock.item.price,
                    quantity = itemRequest.quantity,
                    stock = stock
                )

                var previousQuantity = items[stock.item.name] ?: 0

                items[stock.item.name] = previousQuantity + orderItem.quantity


                totalPrice += orderItem.unitPrice * itemRequest.quantity.toBigDecimal()

                var orderItemSaved = orderItemsRepository.save(orderItem)


            }
        }

        savedOrder.totalPrice = totalPrice

        return OrderResponse(
            orderId = orderId,
            customerName = Customer.fullName,
            totalPrice = totalPrice,
            items = items
        )

    }


}