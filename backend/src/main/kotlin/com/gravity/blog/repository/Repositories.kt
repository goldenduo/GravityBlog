package com.gravity.blog.repository

import com.gravity.blog.entity.Article
import com.gravity.blog.entity.User
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findByUsername(username: String): User?
}

interface ArticleRepository : JpaRepository<Article, Long> {
    fun findByStatusOrderByCreatedAtDesc(status: String, pageable: Pageable): Page<Article>
}
