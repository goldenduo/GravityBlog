package com.gravity.blog.controller

import com.gravity.blog.entity.Article
import com.gravity.blog.repository.ArticleRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.io.File
import java.time.LocalDateTime
import java.util.UUID

data class ArticleDto(
    val title: String,
    val content: String,
    val summary: String?,
    val category: String?,
    val coverImage: String?,
    val tags: String?,
    val status: String
)

@RestController
@RequestMapping("/api/admin/articles")
class AdminArticleController(
    private val articleRepository: ArticleRepository
) {

    @GetMapping
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): Page<Article> {
        val pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"))
        return articleRepository.findAll(pageable)
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): ResponseEntity<Article> {
        val article = articleRepository.findById(id)
        return if (article.isPresent) ResponseEntity.ok(article.get())
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    fun create(@RequestBody dto: ArticleDto): Article {
        val article = Article(
            title = dto.title,
            content = dto.content,
            summary = dto.summary,
            category = dto.category,
            coverImage = dto.coverImage,
            tags = dto.tags,
            status = dto.status
        )
        return articleRepository.save(article)
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: Long, @RequestBody dto: ArticleDto): ResponseEntity<Article> {
        val existingOpt = articleRepository.findById(id)
        if (!existingOpt.isPresent) return ResponseEntity.notFound().build()

        val article = existingOpt.get()
        article.title = dto.title
        article.content = dto.content
        article.summary = dto.summary
        article.category = dto.category
        article.coverImage = dto.coverImage
        article.tags = dto.tags
        article.status = dto.status
        article.updatedAt = LocalDateTime.now()

        return ResponseEntity.ok(articleRepository.save(article))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        articleRepository.deleteById(id)
        return ResponseEntity.noContent().build()
    }
}

@RestController
@RequestMapping("/api/admin/upload")
class UploadController {

    @PostMapping
    fun uploadImage(@RequestParam("file") file: MultipartFile): ResponseEntity<Map<String, String>> {
        val uploadDir = File("uploads")
        if (!uploadDir.exists()) uploadDir.mkdirs()

        val originalFilename = file.originalFilename ?: "image.png"
        val extension = originalFilename.substringAfterLast('.', "png")
        val newFilename = "\${UUID.randomUUID()}.\$extension"

        val destFile = File(uploadDir, newFilename)
        file.transferTo(destFile)

        // Returns relative URL mapped by WebConfig
        return ResponseEntity.ok(mapOf("url" to "/uploads/\$newFilename"))
    }
}
