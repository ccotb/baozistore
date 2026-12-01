package br.com.uninter.baozistore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class testeController {
	
	@GetMapping("/")
	public String inicio() {
		return "API Baozi Store funcionando - Claudeci RU 210147";
	}
}
