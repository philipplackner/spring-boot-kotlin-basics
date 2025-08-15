package com.plcoding.spring_boot_kotlin_basics.service

import com.plcoding.spring_boot_kotlin_basics.QuoteDto
import com.plcoding.spring_boot_kotlin_basics.QuoteEntity

fun QuoteEntity.toDto(): QuoteDto {
    return QuoteDto(
        id = this.id,
        content = this.content,
        author = this.author,
    )
}

fun QuoteDto.toEntity(): QuoteEntity {
    return QuoteEntity(
        id = this.id,
        content = this.content,
        author = this.author,
    )
}