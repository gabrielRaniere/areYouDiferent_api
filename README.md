 **AreYouDifferent API**

API REST desenvolvida com Spring Boot que permite que usuários comentem notícias e analisa automaticamente as opiniões do público usando IA (Google Gemini).

A aplicação coleta notícias da API GNews, gera possíveis tópicos de opinião sobre a notícia usando uma LLM, e classifica automaticamente cada comentário de usuário dentro desses tópicos. Ao final, é possível visualizar estatísticas de opinião dos leitores.

 **Tecnologias utilizadas**
Java
Spring Boot
Spring Security
JWT Authentication
Spring Data JPA
Hibernate
Google Gemini API
GNews API
BCrypt
RestClient (Spring)
** Ideia do projeto**

A proposta do projeto é analisar como o público reage a uma notícia.

**Fluxo geral:**

Usuário cria conta
Usuário faz login e recebe um JWT
Usuário busca uma notícia
Ao comentar pela primeira vez em uma notícia:
A IA gera 5 possíveis opiniões do público
Quando um comentário é enviado:
A IA analisa o comentário
Classifica ele dentro de um dos tópicos
A API calcula a porcentagem de cada opinião entre os leitores
🏗 Arquitetura

**O projeto segue uma estrutura típica de backend em camadas:**

controller
service
client
repository
entity
dto
config
Camadas

Controllers

expõem os endpoints REST

Services

regras de negócio

Clients

comunicação com APIs externas

Repositories

persistência com Spring Data JPA

Entities

mapeamento do banco de dados

**DTOs**

transporte de dados
 Integrações externas
 GNews API

Responsável por fornecer notícias.

https://gnews.io

Exemplo de endpoint utilizado:

https://gnews.io/api/v4/top-headlines
Google Gemini API

**Utilizada para:**

1️⃣ Gerar tópicos de opinião sobre uma notícia

Exemplo de resposta esperada:

{
 "topic_1": "A notícia traz esperança para o futuro",
 "topic_2": "Uma decisão positiva, mas ainda insuficiente",
 "topic_3": "Preciso entender melhor os impactos",
 "topic_4": "Isso parece mais propaganda política",
 "topic_5": "Total absurdo, prejudicará muitas pessoas"
}

2️⃣ Classificar comentários de usuários dentro desses tópicos.

**Autenticação**

A API utiliza JWT com RSA.

Fluxo:

login → geração de token → acesso às rotas protegidas

**Tecnologias:**

NimbusJwtEncoder
NimbusJwtDecoder
RSAPublicKey
RSAPrivateKey

**Senha dos usuários:**

BCryptPasswordEncoder
📌 Endpoints
👤 Usuários
Criar usuário
POST /auth/signin

Body:

{
 "username": "gabriel",
 "password": "12345678"
}
Login
POST /auth/login

Body:

{
 "username": "gabriel",
 "password": "12345678"
}

Resposta:

{
 "token": "jwt-token",
 "expirationTime": 300
}
**Notícias**
Buscar notícias gerais
GET /news?page=1

Retorna lista de notícias.

Buscar notícia específica
GET /news/{search}

Exemplo:

/news/tecnologia
**Comentários**
Criar comentário
POST /news/{tituloNews}/comments

Body:

{
 "message": "Isso é uma ótima notícia para o país."
}

Fluxo interno:

1️⃣ verifica usuário
2️⃣ verifica se já comentou
3️⃣ se for o primeiro comentário da notícia

→ gera tópicos com IA

4️⃣ classifica o comentário dentro de um tópico

Ver estatísticas de opinião
GET /news/{tituloNews}/comments

Resposta:

{
 "Muito favorável": "35.00 %",
 "Favorável": "20.00 %",
 "Neutro": "15.00 %",
 "Crítico": "18.00 %",
 "Muito negativo": "12.00 %"
}