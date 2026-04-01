package com.areyoudifferent.areYouDiferentApi.dto;

public record NewsDto(
		String id, 
		String title,
		String description,
		String content,
		String publishedAt
		) {}
