package com.example.RegisterPracticing.stock

import org.springframework.data.jpa.repository.JpaRepository


interface StockRepository : JpaRepository<Stock, Long> {

    fun findAllByCafeteriaId(cafeteriaId : Long) : List<Stock>

}
