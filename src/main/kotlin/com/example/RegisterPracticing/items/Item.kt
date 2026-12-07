package com.example.RegisterPracticing.items

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "items")
class Item(

    @Id
    @GeneratedValue(GenerationType.IDENTITY)
    val id : Long? = null,

    @Column(nullable = false)
    var name : String,

    @Column(nullable = false, precision = 10, scale = 3)
    var price : BigDecimal

)