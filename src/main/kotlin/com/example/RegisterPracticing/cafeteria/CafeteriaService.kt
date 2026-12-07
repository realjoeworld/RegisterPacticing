package com.example.RegisterPracticing.cafeteria

import com.example.RegisterPracticing.cafeteria.entity.Cafeteria
import com.example.RegisterPracticing.cafeteria.repository.CafeteriaRepository
import com.example.RegisterPracticing.exceptions.ResourceNotFoundException
import com.example.RegisterPracticing.items.dto.itemResponse
import com.example.RegisterPracticing.stock.Stock
import com.example.RegisterPracticing.stock.StockRepository
import com.example.RegisterPracticing.stock.StockService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CafeteriaService(
    private val cafeteriaRepository: CafeteriaRepository,
    private val stockService: StockService,
) {

    fun findCafeteriaById(id : Long) : Cafeteria {

        val cafeteria = cafeteriaRepository.findById(id).orElseThrow( {
            ResourceNotFoundException("Cafeteria cafeteria not found")
        })

        return cafeteria

    }

    @Transactional(readOnly = true)
    fun menu(cafeteriaId : Long) : List<itemResponse> {
        val stocks = stockService.findAllByCafeteriaId(cafeteriaId)

        return stocks.map {
            itemResponse(
                it.id,
                it.item.name,
                it.item.price,
                it.quantity
            )
        }

    }

}