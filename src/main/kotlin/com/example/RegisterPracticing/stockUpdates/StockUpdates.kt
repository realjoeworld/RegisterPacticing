package com.example.RegisterPracticing.stockUpdates

import com.example.RegisterPracticing.cafeteria.entity.Cafeteria
import com.example.RegisterPracticing.items.Item
import com.example.RegisterPracticing.person.entity.Person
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
import org.hibernate.annotations.CreationTimestamp
import java.time.Instant

@Entity
@Table(name = "stock_updates")
class StockUpdates(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id : Long? = null,


    @Column(nullable = false)
    var previousQuantity : Int,

    @Column(nullable = false)
    var newQuantity : Int,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    var employee : Person,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id", nullable = false)
    var stock : Stock,

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    var updatedAt : Instant? = null

    )