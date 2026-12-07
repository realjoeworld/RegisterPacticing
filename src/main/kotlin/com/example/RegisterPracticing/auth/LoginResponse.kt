package com.example.RegisterPracticing.auth

data class LoginResponse(

    val accessToken: String,

    val tokenType: String = "Bearer",

    val expiresIn: Long = 3600L

)