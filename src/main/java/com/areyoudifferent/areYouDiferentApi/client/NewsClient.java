package com.areyoudifferent.areYouDiferentApi.client;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.areyoudifferent.areYouDiferentApi.dto.ArticlesDto;
import com.areyoudifferent.areYouDiferentApi.dto.NewsDto;

@Service
public class NewsClient {
	
	@Autowired
	@Qualifier("restClient")
	RestClient restClient;
	
	@Value("${gnews.api.key}")
	String apiKey;
	
	public ResponseEntity<List<NewsDto>> getAllnews(Integer page) {
		
		return ResponseEntity.ok(restClient.
				get()
				.uri("https://gnews.io/api/v4/top-headlines?category=general&max=10&page="
				+ page + "&lang=pt&apikey=" + apiKey)
				.retrieve()
				.body(ArticlesDto.class).articles());
	}

	public List<NewsDto> getSelectedNews(String search) {
		
		return restClient.
				get()
				.uri("https://gnews.io/api/v4/search?q="+search+"&top-headlines?category=general&max=10&page=1&lang=pt&apikey=" + apiKey)
				.retrieve()
				.body(ArticlesDto.class).articles();
	}
	
}
