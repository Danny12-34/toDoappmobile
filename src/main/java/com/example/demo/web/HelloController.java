package com.example.demo.web;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/hello", produces = MediaType.TEXT_PLAIN_VALUE)
public class HelloController {
	@GetMapping
	public String hello() {
		return "Hello, world!";
	}
}