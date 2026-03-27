package com.gravity.blog.controller

import com.gravity.blog.entity.User
import com.gravity.blog.repository.UserRepository
import com.gravity.blog.security.JwtUtil
import jakarta.annotation.PostConstruct
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class LoginRequest(val username: String, val password: String)
data class LoginResponse(val token: String, val username: String)

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtil: JwtUtil
) {

    @PostConstruct
    fun initDefaultAdmin() {
        if (userRepository.findByUsername("admin") == null) {
            userRepository.save(
                User(
                    username = "admin",
                    passwordHash = passwordEncoder.encode("admin123")
                )
            )
            println("Created default admin user (admin / admin123)")
        }
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Any> {
        val user = userRepository.findByUsername(request.username)
            ?: return ResponseEntity.status(401).body(mapOf("error" to "Invalid credentials"))

        if (!passwordEncoder.matches(request.password, user.passwordHash)) {
            return ResponseEntity.status(401).body(mapOf("error" to "Invalid credentials"))
        }

        val token = jwtUtil.generateToken(user.username)
        return ResponseEntity.ok(LoginResponse(token, user.username))
    }
}
