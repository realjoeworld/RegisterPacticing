package com.example.RegisterPracticing.order

import com.example.RegisterPracticing.cafeteria.entity.Cafeteria
import com.example.RegisterPracticing.person.entity.Person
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
import java.time.Instant

@Entity
@Table(name = "orders")
class Order(

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    val id : Long? = null,


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id" ,nullable = false)
    var customer : Person,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cafeteria_id" ,nullable = false)
    var cafeteria : Cafeteria,

    @Column(nullable = false)
    var createdAt: Instant,

    @Column(nullable = false, precision = 10, scale = 3)
    var totalPrice : BigDecimal,

    @Column(nullable = false)
    var status : String

    )