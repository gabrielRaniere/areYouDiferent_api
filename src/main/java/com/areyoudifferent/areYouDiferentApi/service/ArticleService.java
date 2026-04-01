package com.areyoudifferent.areYouDiferentApi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.areyoudifferent.areYouDiferentApi.client.NewsClient;
import com.areyoudifferent.areYouDiferentApi.dto.NewsDto;

@Service
public class ArticleService {
	
	@Autowired
	NewsClient newsClient;
	
	// here, im saving a notice where someone has at least clicked to comment
	// im returning the list of topics, because im using it in the ComentService layer
	public void createArticle(String title) {
		
		String titleFormated = title.replace(" ", "+").replaceAll("'", "");
		
		@SuppressWarnings("unchecked")
		List<NewsDto> articleSelected = (List<NewsDto>) newsClient.getSelectedNews(titleFormated);
		
		String articleContent = articleSelected.get(0).content();
		
		// aqui faço a chamada do client da llm:
		
	}
	
}
