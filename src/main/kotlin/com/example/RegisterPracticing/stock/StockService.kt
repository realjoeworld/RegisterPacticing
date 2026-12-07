package com.example.RegisterPracticing.stock

import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import org.springframework.stereotype.Service

@Service
class StockService(
    private val stockRepository: StockRepository
) {


    fun findAllByCafeteriaId(cafeteriaId : Long) : List<Stock> {
        return stockRepository.findAllByCafeteriaId(cafeteriaId)
    }

    fun findStockById(id : Long) : Stock {
        return stockRepository.findById(id).orElseThrow({
            ResourceNotFoundException("Stock with id: $id Not Found")
        })
    }





}