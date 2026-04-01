package com.areyoudifferent.areYouDiferentApi.entity;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="comment")
public class Comment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	private User user;
	
	@Column(name = "noticia_id")
	private String noticiaId; 
	
	private String content;
	
	@CreationTimestamp
	private Instant timeStamps;
	
	private String topic;

	public Comment(User user, String noticiaId, String content, String topic) {
		super();
		this.user = user;
		this.noticiaId = noticiaId;
		this.content = content;
		this.topic = topic;
	}
	
	public Comment() {}
}
