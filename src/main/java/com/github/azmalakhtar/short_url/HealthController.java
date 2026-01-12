package com.github.azmalakhtar.short_url;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("health")
public class HealthController {

	@GetMapping("sayhi")
	public String sayHi() {
		return "Hi";
	}
}
