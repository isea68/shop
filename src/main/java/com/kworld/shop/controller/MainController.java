package com.kworld.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class MainController {
	
	@GetMapping("/")
	public String getMethodName() {
		return "index";
	}
	
	@GetMapping("/bbs")
	public String bbs() {
		return "bbs";
	}

}
