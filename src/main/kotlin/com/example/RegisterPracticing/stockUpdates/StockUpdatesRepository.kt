package com.example.RegisterPracticing.stockUpdates

import org.springframework.data.jpa.repository.JpaRepository


interface StockUpdatesRepository : JpaRepository<StockUpdates, Long> {

}
