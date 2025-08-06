package com.plcoding.spring_boot_kotlin_basics

import com.plcoding.spring_boot_kotlin_basics.config.QuotesConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableConfigurationProperties(
	QuotesConfig::class
)
class SpringBootKotlinBasicsApplication

fun main(args: Array<String>) {
	runApplication<SpringBootKotlinBasicsApplication>(*args)
}
