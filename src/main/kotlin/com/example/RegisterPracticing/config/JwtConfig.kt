package com.example.RegisterPracticing.config

import com.nimbusds.jose.jwk.source.ImmutableSecret
import com.nimbusds.jose.proc.SecurityContext
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.security.oauth2.jwt.JwtValidators
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder
import com.nimbusds.jose.jwk.source.JWKSource
import java.util.Base64
import javax.crypto.SecretKey
import javax.crypto.spec.SecretKeySpec

@Configuration
class JwtConfig(

    @Value("\${security.jwt.secret}")
    private val jwtSecret : String

) {

    private fun secretKey() : SecretKey {

        val keyBytes = Base64.getDecoder().decode(jwtSecret)

        require (keyBytes.size == 32) {
            "JWT Token Must Contain At Least 32 bytes"
        }

        return SecretKeySpec(keyBytes, "HmacSHA256")

    }

    @Bean
    fun jwtEncoder() : JwtEncoder {

        val jwkSource : JWKSource<SecurityContext> = ImmutableSecret(secretKey())

        return NimbusJwtEncoder(jwkSource)
    }


    @Bean
    fun jwtDecoder(): JwtDecoder {

        val decoder = NimbusJwtDecoder
            .withSecretKey(secretKey())
            .macAlgorithm(MacAlgorithm.HS256)
            .build()

        decoder.setJwtValidator(
            JwtValidators.createDefaultWithIssuer("cafeteria-api")
        )

        return decoder
    }

}