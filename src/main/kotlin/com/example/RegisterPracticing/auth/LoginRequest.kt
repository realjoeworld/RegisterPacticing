package com.example.RegisterPracticing.auth

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Email

data class LoginRequest(

    @field:NotBlank
    @field:Email
    val email: String,

    @field:NotBlank
    val password: String

)