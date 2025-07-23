package com.plcoding.spring_boot_kotlin_basics

class QuoteNotFoundException(
    private val id: Long
): RuntimeException(
    "A quote with ID $id not found"
)