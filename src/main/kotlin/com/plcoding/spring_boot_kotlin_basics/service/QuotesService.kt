package com.plcoding.spring_boot_kotlin_basics.service

import com.plcoding.spring_boot_kotlin_basics.QuoteDto
import com.plcoding.spring_boot_kotlin_basics.QuoteNotFoundException
import com.plcoding.spring_boot_kotlin_basics.repository.QuotesRepository
import org.springframework.stereotype.Service

@Service
class QuotesService(
    private val quotesRepository: QuotesRepository
) {
    fun getQuotes() = quotesRepository.getQuotes()

    fun insertQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository.insertQuote(quote)
    }

    fun updateQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository.updateQuote(quote)
    }

    fun deleteQuote(quoteId: Long) {
        if(!quotesRepository.deleteQuote(quoteId)) {
            throw QuoteNotFoundException(quoteId)
        }
    }
}