# ForumHub API

Projeto desenvolvido utilizando **Java e Spring Boot** para criação de uma **API REST de um fórum de discussão**.

A aplicação permite **criar, listar, visualizar, atualizar e excluir tópicos de discussão**.

---

# Tecnologias utilizadas

* Java 21
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Security
* MySQL
* Maven

---

# Estrutura do projeto

O projeto está organizado em camadas para facilitar a manutenção e organização do código.

src/main/java/com/forumhub

controller
dto
model
repository

### Controller

Responsável por receber as requisições HTTP e retornar as respostas da API.

### DTO

Objetos utilizados para transferência de dados entre cliente e servidor.

### Model

Contém as entidades da aplicação, que representam as tabelas do banco de dados.

### Repository

Camada responsável pela comunicação com o banco de dados utilizando Spring Data JPA.

---

# Funcionalidades implementadas

A API atualmente possui as seguintes funcionalidades:

## Criar tópico

POST /topicos

Exemplo de requisição:

```
{
 "titulo": "Erro Spring",
 "mensagem": "Projeto não inicia",
 "autor": "Junior",
 "curso": "Java"
}
```

---

## Listar tópicos

GET /topicos

Retorna todos os tópicos cadastrados no banco de dados.

---

## Detalhar tópico

GET /topicos/{id}

Retorna os dados de um tópico específico.

---

## Atualizar tópico

PUT /topicos

Exemplo de requisição:

```
{
 "id": 1,
 "titulo": "Novo titulo"
}
```

---

## Deletar tópico

DELETE /topicos/{id}

Remove um tópico do banco de dados.

---

# Banco de dados

O projeto utiliza **MySQL**.

Configuração no arquivo:

application.properties

Exemplo:

```
spring.datasource.url=jdbc:mysql://localhost:3306/forumhub
spring.datasource.username=forumhub
spring.datasource.password=123456
```

O Hibernate está configurado para **criar e atualizar automaticamente as tabelas**.

---

# Como executar o projeto

1. Clonar o repositório

```
git clone <url-do-repositorio>
```

2. Entrar na pasta do projeto

```
cd forumhub
```

3. Executar a aplicação

```
mvn spring-boot:run
```

A aplicação iniciará em:

```
http://localhost:8080
```

---

# Testes da API

Os endpoints podem ser testados utilizando ferramentas como Postman ou Insomnia.

---

# Status do projeto

Projeto em desenvolvimento.

Atualmente já possui:

* Estrutura básica da API
* CRUD de tópicos
* Integração com banco de dados
* Utilização de DTOs
* Testes de endpoints via ferramentas de API
