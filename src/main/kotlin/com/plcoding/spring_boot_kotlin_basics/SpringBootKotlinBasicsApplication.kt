package com.plcoding.spring_boot_kotlin_basics

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringBootKotlinBasicsApplication

fun main(args: Array<String>) {
	runApplication<SpringBootKotlinBasicsApplication>(*args)
}
