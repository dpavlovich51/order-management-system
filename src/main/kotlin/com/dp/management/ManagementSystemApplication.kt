package com.dp.management

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.kafka.annotation.EnableKafka
import org.springframework.scheduling.annotation.EnableScheduling

@EnableKafka
@EnableScheduling
@SpringBootApplication
class ManagementSystemApplication

fun main(args: Array<String>) {
    runApplication<ManagementSystemApplication>(*args)
}
