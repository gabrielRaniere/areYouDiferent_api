package com.areyoudifferent.areYouDiferentApi.client;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.areyoudifferent.areYouDiferentApi.dto.CandidateDto;

@Service
public class LlmClient {
	@Autowired
	@Qualifier("restClientLlm")
	RestClient restClient;
	
	@Value("${GEMINI_API_KEY}")
	String apiKey;
	
	public String generateTopics(String title, String content) {
		
		String prompt = "Você analisa comentários de notícias.\n\n"
		        + "Com base no título e conteúdo, gere 5 possíveis opiniões que leitores escreveriam nos comentários.\n\n"
		        + "Regras:\n"
		        + "- Cada tópico deve ser uma reação do público.\n"
		        + "- Use um gradiente de opinião:\n"
		        + "1 = muito favorável / otimista\n"
		        + "2 = favorável\n"
		        + "3 = neutro ou misto\n"
		        + "4 = crítico\n"
		        + "5 = oposição forte / muito pessimista\n"
		        + "- Uma frase curta por tópico.\n"
		        + "- Não resuma a notícia.\n\n"
		        + "Responda apenas com JSON válido:\n\n"
		        + "{\n"
		        + "\"topic_1\": \"\",\n"
		        + "\"topic_2\": \"\",\n"
		        + "\"topic_3\": \"\",\n"
		        + "\"topic_4\": \"\",\n"
		        + "\"topic_5\": \"\"\n"
		        + "}\n\n"
		        + "T: " + title + "\n"
		        + "C: " + content;
		
		// corpo da requizição ( um bastante complexo.. ) 
		Map<String, Object> body = Map.of(
				"contents", List.of(
				Map.of(
						"parts", List.of(
									Map.of("text", prompt)
								)
						)
				)
			);
		
		
		CandidateDto response = restClient.post()
                .uri("/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey)
                .body(body)
                .retrieve()
                .body(CandidateDto.class);
		
		// aqui eu retorno os tópicos que a notícia possui
		return response.candidates().get(0).content().parts().get(0).text();
	}
	
	public String analysisCommentTopic(String newsContent, String topics, String commentMessage) {
		
		String prompt = "Você analisa comentários de notícias.\n\n"
		        + "Sua tarefa é identificar em qual dos tópicos de opinião abaixo o comentário melhor se encaixa.\n\n"
		        + "Regras:\n"
		        + "- Compare o comentário com os tópicos fornecidos.\n"
		        + "- Escolha apenas UM tópico.\n"
		        + "- Retorne apenas o texto exato do tópico correspondente.\n"
		        + "- Não explique nada.\n"
		        + "- Não gere JSON.\n\n"
		        + "Conteúdo da notícia:\n"
		        + newsContent + "\n\n"
		        + "Tópicos de opinião:\n"
		        + topics + "\n\n"
		        + "Comentário do leitor:\n"
		        + commentMessage + "\n\n"
		        + "Tópico correspondente:";
		
		Map<String, Object> body = Map.of(
				"contents", List.of(
				Map.of(
						"parts", List.of(
									Map.of("text", prompt)
								)
						)
				)
			);
		
		CandidateDto response = restClient.post()
		.uri("/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey)
		.body(body)
		.retrieve()
		.body(CandidateDto.class);
		
		return response.candidates().get(0).content().parts().get(0).text();
	}
}
