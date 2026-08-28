# Basic comands

Run Spring App:

```bash
./mvnw spring-boot:run
```

# Spring dependencies

1. Run application web with endpoints like quarkus:dev

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

2. Something like quarkus live reload:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <scope>runtime</scope>
    <optional>true</optional>
</dependency>
```

3. To validade the inputs:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

# Cross-reference (from-to)

Aqui está a tabela unificada com o de-para completo entre Quarkus e Spring Boot, detalhando as anotações e os comportamentos no ecossistema do Spring:

| Categoria                    | Quarkus (Jakarta EE / MicroProfile)      | Spring Boot                                                | O que faz no Spring?                                                                                                                                                              |
| ---------------------------- | ---------------------------------------- | ---------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **Escopo e Injeção (IoC)**   | `@ApplicationScoped`                     | `@Component`                                               | Anotação genérica para transformar a classe em um Bean gerenciado pelo Spring.                                                                                                    |
|                              | `@ApplicationScoped`                     | `@Service`                                                 | Especialização de `@Component` para classes que contêm as **regras de negócio**.                                                                                                  |
|                              | `@ApplicationScoped`                     | `@Repository`                                              | Especialização de `@Component` para as interfaces/classes de **acesso a banco de dados**.                                                                                         |
|                              | `@Inject`                                | `@Autowired`                                               | **Injeta dependências**. _(Dica: pode ser omitido se a injeção for feita via construtor, que é a prática recomendada em ambos)._                                                  |
|                              | `@ConfigProperty(name="chave")`          | `@Value("${chave}")`                                       | Injeta valores lidos dos arquivos de configuração (`application.properties` ou `yml`).                                                                                            |
| **API REST (Controladores)** | `@Path("/caminho")`                      | `@RestController` + `@RequestMapping("/caminho")`          | `@RestController` define a classe como Controller (já serializando retornos para JSON). O `@RequestMapping` define a rota base da classe.                                         |
|                              | `@GET`, `@POST`, `@PUT`, `@DELETE`       | `@GetMapping`, `@PostMapping`, etc.                        | Mapeia o verbo HTTP para o método correspondente.                                                                                                                                 |
|                              | `@PathParam("id")`                       | `@PathVariable("id")`                                      | Extrai valores dinâmicos diretamente da rota URL (ex: `/users/{id}`).                                                                                                             |
|                              | `@QueryParam("nome")`                    | `@RequestParam("nome")`                                    | Extrai parâmetros passados via Query String (ex: `/users?nome=valor`).                                                                                                            |
|                              | `@Produces`, `@Consumes`                 | Parâmetros `produces` e `consumes`                         | No Spring, isso é passado dentro do mapping: `@GetMapping(produces = "application/json")`.                                                                                        |
|                              | `Response`                               | `ResponseEntity<T>`                                        | Objeto usado para manipular com precisão o Status HTTP, Headers e o corpo do retorno.                                                                                             |
| **Acesso a Dados (JPA)**     | `PanacheRepository<Entity>`              | `JpaRepository<Entity, IdType>`                            | Interface principal do **Spring Data JPA**. Traz métodos prontos de CRUD e paginação.                                                                                             |
|                              | Padrão _Active Record_ (`PanacheEntity`) | Padrão _Repository_                                        | O Spring não possui padrão Active Record oficial; o encapsulamento das queries é sempre feito nas interfaces `@Repository`.                                                       |
| **Testes**                   | `@QuarkusTest`                           | `@SpringBootTest` ou `@ExtendWith(MockitoExtension.class)` | Sobe todo o contexto do Spring (Application Context metodologia pesada) para testes de integração de ponta a ponta. OU como o está sendo injetado via construtor Mockito é melhor |
|                              | `@InjectMock`                            | `@Autowired` ou `@InjectMock`                              | Substitui um Bean real por um Mock do Mockito dentro do contexto de testes do Spring.                                                                                             |
|                              | `@Mock`                                  | `@MockitoBean` ou `@Mock`                                  | Substitui um Bean real por um Mock do Mockito dentro do contexto de testes do Spring.                                                                                             |
|                              | `RestAssured`                            | `MockMvc`                                                  | Utilitário padrão do Spring para chamar os endpoints e testar a camada Web de forma rápida, sem alocar uma porta HTTP real.                                                       |
|                              | Não possui equivalente direto            | `@WebMvcTest(Classe.class)`                                | Teste fatiado (_slice test_). Sobe apenas o contexto Web de um Controller específico, ignorando serviços e banco de dados. Ideal para testes unitários da API.                    |
