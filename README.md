🌦️ Weather API

Uma API REST simples desenvolvida em Java 17 com Spring Boot 4, que consome a API do OpenWeatherMap para consultar informações climáticas de uma cidade.

Tecnologias utilizadas
Java 17
Spring Boot 4
Maven
Lombok
OpenWeatherMap API
Como executar
Clone o repositório:
git clone https://github.com/Vitorerix/temperature.git
Acesse a pasta do projeto.
Configure sua chave da API no arquivo application.properties:
openweather.api.url=https://api.openweathermap.org/data/2.5/weather
openweather.api.key=SUA_API_KEY

Observação: A chave da API foi removida do repositório por questões de segurança.

Execute a aplicação.

A API ficará disponível em:

http://localhost:8080
Endpoint

Consultar o clima de uma cidade:

GET /clima/{cidade}
Exemplo
GET http://localhost:8080/clima/Sao Paulo
Resposta
{
  "main": {
    "temp": 22.4,
    "humidity": 68
  },
  "name": "São Paulo"
}
Objetivo

Este projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais do Spring Boot, como:

Controllers
Services
DTOs
Injeção de Dependência
Consumo de APIs REST
Configuração com application.properties

Autor

Desenvolvido por Vitor como projeto de estudos em Java e Spring Boot.
