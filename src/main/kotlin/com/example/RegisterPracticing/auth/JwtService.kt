package com.example.RegisterPracticing.auth

import org.springframework.security.oauth2.jwt.JwtEncoder
import org.springframework.stereotype.Service
import org.springframework.security.core.Authentication
import org.springframework.security.oauth2.jose.jws.MacAlgorithm
import org.springframework.security.oauth2.jwt.JwsHeader
import org.springframework.security.oauth2.jwt.JwtClaimsSet
import org.springframework.security.oauth2.jwt.JwtEncoderParameters
import java.time.Instant

@Service
class JwtService(
    private val jwtEncoder : JwtEncoder
) {

    fun generateToken(authentication : Authentication): String {

        val now = Instant.now()

        val roles = authentication.authorities.map {
            it.authority?.removePrefix("ROLE_")
        }

        val claims = JwtClaimsSet.builder()
            .issuer("cafeteria-api")
            .issuedAt(now)
            .expiresAt(now.plusSeconds(3600))
            .subject(authentication.name)
            .claim("roles", roles)
            .build()

        val header = JwsHeader.with(MacAlgorithm.HS256).build()

        return jwtEncoder.encode(
            JwtEncoderParameters.from(header, claims)
        ).tokenValue


    }

}