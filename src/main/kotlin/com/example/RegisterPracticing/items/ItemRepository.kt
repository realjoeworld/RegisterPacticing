package com.example.RegisterPracticing.items

import org.springframework.data.jpa.repository.JpaRepository


interface ItemRepository : JpaRepository<Item, Long> {



}
