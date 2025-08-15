package com.plcoding.spring_boot_kotlin_basics.repository

import com.plcoding.spring_boot_kotlin_basics.QuoteDto
import com.plcoding.spring_boot_kotlin_basics.QuoteEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface QuotesRepository: JpaRepository<QuoteEntity, Long> {
    fun findByContentContainsIgnoreCase(query: String): List<QuoteEntity>

    @Query("""
        SELECT q
        FROM QuoteEntity q
        WHERE q.content LIKE '%' || :query || '%' 
    """)
    fun searchQuotes(query: String): List<QuoteEntity>
}