package com.gravity.blog.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "articles")
data class Article(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var title: String,

    @Column(columnDefinition = "TEXT", nullable = false)
    var content: String,

    @Column(length = 500)
    var summary: String? = null,

    @Column
    var category: String? = null,

    @Column(name = "cover_image")
    var coverImage: String? = null,

    // Comma-separated or JSON string, storing simply as string for MVP
    @Column
    var tags: String? = null,

    // DRAFT or PUBLISHED
    @Column(nullable = false)
    var status: String = "DRAFT",

    @Column(nullable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = false)
    var updatedAt: LocalDateTime = LocalDateTime.now()
)
