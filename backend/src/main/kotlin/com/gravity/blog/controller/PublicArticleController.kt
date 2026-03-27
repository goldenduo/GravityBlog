package com.gravity.blog.controller

import com.gravity.blog.entity.Article
import com.gravity.blog.repository.ArticleRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/public/articles")
class PublicArticleController(
    private val articleRepository: ArticleRepository
) {

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<Article> {
        // Only return published articles
        val pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))
        return articleRepository.findByStatusOrderByCreatedAtDesc("PUBLISHED", pageable)
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): ResponseEntity<Article> {
        val article = articleRepository.findById(id)
        return if (article.isPresent && article.get().status == "PUBLISHED") {
            ResponseEntity.ok(article.get())
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
