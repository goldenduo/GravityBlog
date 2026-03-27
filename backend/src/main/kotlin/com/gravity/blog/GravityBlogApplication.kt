package com.gravity.blog

import org.h2.tools.Server
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GravityBlogApplication

fun main(args: Array<String>) {
    // 1. Programmatically start H2 TCP Server before Spring context initializes data sources
    // This allows external tools and the application itself to access it via jdbc:h2:tcp://...
    try {
        val h2Server = Server.createTcpServer(
            "-tcp", 
            "-tcpAllowOthers", 
            "-tcpPort", "9092", 
            "-baseDir", "./data", 
            "-ifNotExists"
        ).start()
        println("H2 TCP Server started programmatically on port 9092 with baseDir: ./data")
    } catch (e: Exception) {
        println("H2 Server issue (possibly already running): ${e.message}")
    }
    
    // 2. Start Spring Boot App
    runApplication<GravityBlogApplication>(*args)
}
