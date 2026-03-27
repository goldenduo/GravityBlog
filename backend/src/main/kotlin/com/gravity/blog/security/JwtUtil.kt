package com.gravity.blog.security

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import java.util.Date
import javax.crypto.SecretKey
import java.util.Base64

@Component
class JwtUtil(
    @Value("\${app.jwt.secret}") private val base64Secret: String,
    @Value("\${app.jwt.expiration}") private val expirationMs: Long
) {

    private val secretKey: SecretKey by lazy {
        val decodedKey = Base64.getDecoder().decode(base64Secret)
        Keys.hmacShaKeyFor(decodedKey)
    }

    fun generateToken(username: String): String {
        return Jwts.builder()
            .subject(username)
            .issuedAt(Date())
            .expiration(Date(System.currentTimeMillis() + expirationMs))
            .signWith(secretKey)
            .compact()
    }

    fun validateTokenAndGetUsername(token: String): String? {
        return try {
            val claims: Claims = Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .payload
            
            claims.subject
        } catch (e: Exception) {
            null
        }
    }
}
