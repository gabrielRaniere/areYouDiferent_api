package com.areyoudifferent.areYouDiferentApi.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.areyoudifferent.areYouDiferentApi.dto.CommentRequestDto;
import com.areyoudifferent.areYouDiferentApi.service.CommentService;

@RestController
public class CommentController {
	
	@Autowired
	CommentService commentService;
	
	@PostMapping("/news/{tituloNews}/comments")
	public ResponseEntity<Void> createComment(@PathVariable String tituloNews,
			JwtAuthenticationToken token, @RequestBody(required = true) CommentRequestDto message) {
		
		return commentService.createNewComment(tituloNews, token, message);
	}
	
	@GetMapping("/news/{tituloNews}/comments")
	public ResponseEntity<Map<String, String>> getTopicsPorcentagesFromSelectedArticle(@PathVariable String tituloNews,
			JwtAuthenticationToken token) {
		
		return commentService.getTopicsPorcentagesFromSelectedArticle(tituloNews, token);
	}
}
