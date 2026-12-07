package com.example.RegisterPracticing.exceptions

import com.fasterxml.jackson.annotation.JsonInclude
import org.springframework.http.HttpStatus
import java.time.Instant

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ErrorResponse(
    val timestamp: Instant = Instant.now(),
    val status: Int,
    val error : String,
    val message: String,
    val path : String,
    val fieldErrors: Map<String,String>? = null
)