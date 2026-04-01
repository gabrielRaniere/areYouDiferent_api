package com.areyoudifferent.areYouDiferentApi.service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;

import com.areyoudifferent.areYouDiferentApi.client.LlmClient;
import com.areyoudifferent.areYouDiferentApi.client.NewsClient;
import com.areyoudifferent.areYouDiferentApi.dto.CommentRequestDto;
import com.areyoudifferent.areYouDiferentApi.dto.NewsDto;
import com.areyoudifferent.areYouDiferentApi.entity.Article;
import com.areyoudifferent.areYouDiferentApi.entity.Comment;
import com.areyoudifferent.areYouDiferentApi.entity.User;
import com.areyoudifferent.areYouDiferentApi.repository.ArticleRepository;
import com.areyoudifferent.areYouDiferentApi.repository.CommentRepository;
import com.areyoudifferent.areYouDiferentApi.repository.UserRepository;
import com.areyoudifferent.areYouDiferentApi.service.exceptions.UserAlreadyCommentedException;

import jakarta.transaction.Transactional;

@Service
public class CommentService {

	@Autowired
	UserRepository userRepository;
	@Autowired
	CommentRepository commentRepository;
	@Autowired
	ArticleRepository articleRepository;
	
	@Autowired
	LlmClient llmClient;
	
	@Autowired
	NewsClient newsClient;
	
	@Transactional
	public ResponseEntity<Void> createNewComment(String tituloNews, JwtAuthenticationToken token,
			CommentRequestDto message) {
		
		// pega usuario através do token
		var user = userRepository.findById(Long.valueOf(token.getName()));
		
		// nunca chegará aqui, pois para estar autenticado precisa existir um user.
		if(user.isEmpty()) {
			throw new NoSuchElementException("usuário não existe");
		}
		
		List<NewsDto> articleSelected = newsClient.getSelectedNews(tituloNews);
		
		if(articleSelected.size() != 1 ) {
			throw new NoSuchElementException("noticia não existe");
		}
		
		NewsDto article = articleSelected.get(0);
		
		// primeiro devo ver se a notícia não tem comentário, se não :
		List<Comment> comentariosAnterioresNoticia = commentRepository.findAllByNoticiaId(tituloNews);
		
		if(verifyuserAlreadyCommented(comentariosAnterioresNoticia, user.get().getId())) {
			throw new UserAlreadyCommentedException();
		}; 
		
		if(comentariosAnterioresNoticia.size() == 0) {
			String topics = llmClient.generateTopics(article.title(), article.content());
			
			articleRepository.save(new Article(tituloNews, topics));
		}
		
		Comment comment = creationOfCommentEntity(tituloNews, user, message.message());
		
		selectTopicOfcomment(tituloNews, message.message(), comment, article);
		
		commentRepository.save(comment);
		
		return ResponseEntity.ok().build();
	}
	
	private boolean verifyuserAlreadyCommented(List<Comment> comentariosAnterioresNoticia, Long idCurrentUser) {
		
		List<Long> ids = comentariosAnterioresNoticia.stream().map(obj -> obj.getUser().getId())
		.collect(Collectors.toList());
		
		return ids.contains(idCurrentUser);
	}

	private Comment creationOfCommentEntity(String tituloNews, Optional<User> user, String message) {
		Comment comment = new Comment();
		comment.setNoticiaId(tituloNews);
		comment.setUser(user.get());
		comment.setContent(message);
		
		return comment;
	}
	
	private void selectTopicOfcomment(String tituloNews, String message, Comment comment,NewsDto article) {
		var articleDb = articleRepository.findFirstByTitle(tituloNews);
		String topicOfThisComment = llmClient.analysisCommentTopic
				(message, articleDb.getTopics(), article.content());
		comment.setTopic(topicOfThisComment);
	}

	public ResponseEntity<Map<String, String>> getTopicsPorcentagesFromSelectedArticle(String tituloNews,
			JwtAuthenticationToken token) {
		
			var user = userRepository.findById(Long.valueOf(token.getName()));
			if(user.isEmpty()) {
				throw new NoSuchElementException("usuário não existe");
			}
			
			String topicsString = articleRepository.findFirstByTitle(tituloNews).getTopics();
			
			List<Comment> commentsOfThisArticle = commentRepository.findAllByNoticiaId(tituloNews);
			
			Map<String, String> topicsStructuredWithPercentage = new HashMap<>();
			
			Arrays.asList(topicsString.split("\",")).stream()
			.forEach((topic) -> {
				String[] subTopic = topic.split(":");
				
				int totalTopicSelected = 0;
				
				for(var comment: commentsOfThisArticle) {
					
					if(subTopic[1].contains(comment.getTopic())) {
						totalTopicSelected++;
					};
					
				}
				
				Double totalTopicSelectedPercentage = 0.0;
				if(totalTopicSelected > 0) {
					totalTopicSelectedPercentage = (double)(totalTopicSelected * 100) / commentsOfThisArticle.size();
				}
				
				String formated = String.format("%.2f %%", totalTopicSelectedPercentage);
				
				topicsStructuredWithPercentage.put(subTopic[1].replace("\\", ""), formated);
			});
			
		return ResponseEntity.ok(topicsStructuredWithPercentage);
	}
	
}
