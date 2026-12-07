package com.example.RegisterPracticing.items.dto

import java.math.BigDecimal

data class itemResponse(

    val name: String,
    val price: BigDecimal,
    val quantity: Int
)