# ☁️ ClimaAPI

API REST em **Java + Spring Boot** que consulta a previsão do tempo de **Belo Horizonte** na [Open-Meteo](https://open-meteo.com/) e devolve os dados por um endpoint próprio.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## O que faz

Expõe `GET /clima`, que chama a API sazonal da Open-Meteo e retorna a previsão com:

- temperatura (horária, máxima e mínima diárias)
- umidade relativa do ar
- velocidade e direção do vento
- código do tempo (`weather_code`)

Se a Open-Meteo responder com erro, a API devolve uma mensagem com o código HTTP recebido.

## Arquitetura

```
ClimaAPI/src/main/java/com/example/ClimaAPI
├── ClimaApiApplication.java      # ponto de entrada do Spring Boot
├── controller/ClimaController.java  # expõe GET /clima
└── service/ClimaService.java        # consome a Open-Meteo com RestTemplate
```

O controller recebe o `ClimaService` por **injeção de dependência via construtor**, separando a camada HTTP da lógica de integração.

## Como rodar

Requer **Java 25**. O Maven Wrapper já vem no projeto.

```bash
git clone https://github.com/thuzada/ClimaApi.git
cd ClimaApi/ClimaAPI
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

Depois acesse:

```bash
curl http://localhost:8080/clima
```

## Próximos passos

- [ ] Receber latitude e longitude por parâmetro (`/clima?lat=...&lon=...`)
- [ ] Mapear a resposta para DTOs em vez de devolver o JSON bruto
- [ ] Tratar erros com `@ControllerAdvice` e status HTTP adequados
- [ ] Testes do service com mock da API externa
