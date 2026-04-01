package com.areyoudifferent.areYouDiferentApi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.areyoudifferent.areYouDiferentApi.client.NewsClient;
import com.areyoudifferent.areYouDiferentApi.dto.NewsDto;

@RestController
public class NewsController {
	
	@Autowired
	NewsClient client;
	
	@GetMapping("/news")
	public ResponseEntity<List<NewsDto>> getGeneralnews(@RequestParam Integer page) {
		return client.getAllnews(page);
	}
	
	@GetMapping("/news/{search}")
	public ResponseEntity<List<NewsDto>> getSelectedNews(@PathVariable String search) {
		return ResponseEntity.ok(client.getSelectedNews(search));
	}
}
