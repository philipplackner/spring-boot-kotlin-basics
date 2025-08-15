package com.plcoding.spring_boot_kotlin_basics.service

import com.plcoding.spring_boot_kotlin_basics.QuoteDto
import com.plcoding.spring_boot_kotlin_basics.QuoteNotFoundException
import com.plcoding.spring_boot_kotlin_basics.config.QuotesConfig
import com.plcoding.spring_boot_kotlin_basics.repository.QuotesRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Service

@Service
class QuotesService(
    private val quotesRepository: QuotesRepository,
    @param:Value($$"${MY_CUSTOM_ENV_VARIABLE}")
    private val customVariable: String,
    private val quotesConfig: QuotesConfig,
) {

    init {
        println("Custom variable is $customVariable")

        println(quotesConfig)
    }

    fun getQuotes(query: String?): List<QuoteDto> {
        return if(query != null) {
            quotesRepository
                .searchQuotes(query)
                .map { it.toDto() }
        } else {
            quotesRepository
                .findAll()
                .map { it.toDto() }
        }
    }

    fun insertQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository
            .save(
                quote.toEntity().apply {
                    this.id = 0
                }
            )
            .toDto()
    }

    fun updateQuote(quote: QuoteDto): QuoteDto {
        return quotesRepository
            .save(
                quote.toEntity()
            )
            .toDto()
    }

    fun deleteQuote(quoteId: Long) {
        quotesRepository.deleteById(quoteId)
    }
}