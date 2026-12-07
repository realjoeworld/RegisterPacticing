package com.example.RegisterPracticing.menu

import com.example.RegisterPracticing.cafeteria.CafeteriaService
import com.example.RegisterPracticing.items.dto.itemResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/cafeterias")
class cafeteriaController(
    private val cafeteriaService: CafeteriaService
) {

    @GetMapping("/{id}/menu")
    fun menu(@PathVariable("id") id: Long): List<itemResponse> {
        return cafeteriaService.menu(id)
    }


}
