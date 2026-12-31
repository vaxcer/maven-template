package com.example

import org.vaxcer.web.annotation.Controller
import org.vaxcer.web.annotation.GetMapping

@Controller
class HelloController {
    @GetMapping("/hello")
    fun hello(): Map<String, String> = mapOf("message" to "Hello, Vaxcer!")
}
