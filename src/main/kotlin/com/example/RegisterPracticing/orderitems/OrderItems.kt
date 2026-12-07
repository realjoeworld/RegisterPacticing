package com.example.RegisterPracticing.orderitems

import com.example.RegisterPracticing.order.Order
import com.example.RegisterPracticing.stock.Stock
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "order_items")
class OrderItems(

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    val id : Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    var order : Order,

    @Column(nullable = false)
    var unitPrice : BigDecimal,

    @Column(nullable = false)
    var quantity : Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    var stock: Stock

    )