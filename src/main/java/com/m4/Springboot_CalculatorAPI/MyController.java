package com.m4.Springboot_CalculatorAPI;
	
	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RequestParam;
	import org.springframework.web.bind.annotation.ResponseBody;

	@Controller
	public class MyController {
		@RequestMapping("/hello")
		@ResponseBody
		public String hello() {
			return "hello this is working";
		}
		@RequestMapping("/demo")
		@ResponseBody
		public String demo(@RequestParam int a, @RequestParam int b) {
			return "demo this is working" + (a+b);
			
			
		}
		@RequestMapping("/dummy")
		public String dummy() {
			return "dummy.html";
	}}



