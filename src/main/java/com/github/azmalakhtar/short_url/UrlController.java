package com.github.azmalakhtar.short_url;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class UrlController {
	private final LongUrlRepository urlRepository;

	@PostMapping("short")
	public LongUrl shorten(@RequestBody String url) {
		return urlRepository.save(new LongUrl(null, url));
	}
}
