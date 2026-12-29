# FJU - Jundiaí

API de um app que concentra desafios entre times, gerenciamento de pontos e outras funcionalidades.

>Projeto em construção.

## Tecnologias

- Java 25
- Spring Boot

## Como rodar

```powershell
.\mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

Arquitetura MVC
- **Controller:** Camada responsável por receber requisições e devolver as respostas.
- **Service:** Camada responsável pelas regras de negócio.

## Rotas

| Método | Rota | Descrição |
|---|---|---|
| GET | `/health` | Informa se a API está em funcionamento |