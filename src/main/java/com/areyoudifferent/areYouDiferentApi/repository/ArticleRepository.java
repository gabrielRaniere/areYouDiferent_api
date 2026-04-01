package com.areyoudifferent.areYouDiferentApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.areyoudifferent.areYouDiferentApi.entity.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>{
	public Article findFirstByTitle(String title);
}
