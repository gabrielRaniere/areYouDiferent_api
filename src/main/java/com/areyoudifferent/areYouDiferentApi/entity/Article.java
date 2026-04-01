package com.areyoudifferent.areYouDiferentApi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Article {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String title;
	
	@Column(length = 1500)
	private String topics;
	
	public Article() {}

	public Article(String title, String topics) {
		super();
		this.title = title;
		this.topics = topics;
	}	
}
