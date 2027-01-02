# 💈 Gestor de Barbearia — API REST

API REST para gerenciar a **fila de atendimento** de uma barbearia: clientes entram na fila por ordem de chegada, são chamados para o atendimento, podem consumir produtos e, ao final, o atendimento é finalizado com a forma de pagamento.

O projeto é organizado em **camadas inspiradas em DDD** (`domain`, `application`, `infrastructure`): as regras de negócio ficam no domínio, sem dependência de framework, e o Spring, o JPA e o MySQL ficam na infraestrutura.

![Java](https://img.shields.io/badge/Java_25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot_4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit_5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Mockito](https://img.shields.io/badge/Mockito-78A641?style=for-the-badge&logoColor=white)
![H2](https://img.shields.io/badge/H2_Database-004088?style=for-the-badge&logoColor=white)
![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

> 🚧 **Em desenvolvimento** — veja os [próximos passos](#-próximos-passos).

---

## 📌 Funcionalidades

- **Fila por ordem de chegada:** ao cadastrar o cliente, ele entra automaticamente na fila.
- **Chamar o próximo:** o primeiro da fila passa para `ATENDIMENTO_EM_ANDAMENTO`, com o horário de início registrado.
- **Consultar o atendimento atual** e os **cancelados**, **cancelar** quem ainda está na fila e **excluir** atendimentos.
- **Adicionar produtos ao atendimento** com baixa de estoque validada no domínio.
- **Remover um produto do atendimento**, devolvendo a quantidade ao estoque.
- **Finalizar o atendimento** informando a forma de pagamento (`DINHEIRO`, `CARTAO` ou `PIX`): o valor total é somado a partir dos itens consumidos, e o pagamento é registrado como `PAGO`.
- **Consultar os pagamentos**: listagem de todos e busca por ID, com o cliente, os horários, os itens consumidos e a forma de pagamento.
- **Pagamento protegido no domínio:** não aceita confirmar sem forma de pagamento nem confirmar duas vezes.
- **Resposta do atendimento com os itens**, o subtotal de cada produto e o valor total.
- **CRUD completo** de produtos e categorias, e cadastro, consulta e alteração de clientes.
- **Bean Validation nos requests** (`@Valid`, `@NotBlank`, `@NotNull`, `@Positive`), com as mensagens de cada campo devolvidas no JSON de erro.
- **Status HTTP corretos:** `201 Created` nos cadastros, `200 OK` nas consultas e alterações, `204 No Content` nas exclusões.
- **Documentação interativa com Swagger** (springdoc-openapi) para testar os endpoints pelo navegador.
- **Valores em `BigDecimal`**, para não ter erro de arredondamento com dinheiro.
- **Testes automatizados com JUnit 5 e Mockito**: regras de domínio, casos de uso de cadastro, atendimento e pagamento, cenários de erro, e repositórios (`@DataJpaTest` com banco H2 em memória).
- **Tratamento global de exceções** com `@RestControllerAdvice`, convertendo cada tipo de erro no status HTTP adequado e devolvendo sempre o mesmo JSON de erro (`dataHora`, `status`, `erro`, `mensagem`, `caminho`).

---

## 🧱 Arquitetura

```
HTTP Request → Controller → Use Case → Domain → Repository → MySQL
               (web)        (application) (regras)  (interface no domínio,
                                                     implementação JPA)
```

```
src/main/java/com/barbearia
├── domain                  # Regras de negócio — sem Spring, sem JPA
│   ├── model               # Atendimento, Cliente, Produto, Categoria, Pagamento
│   ├── enums               # StatusAtendimento, StatusPagamento, FormaPagamento
│   ├── exception           # DomainException
│   └── repository          # Interfaces de repositório
├── application             # Orquestração dos casos de uso
│   ├── usecase             # Um caso de uso por classe (ChamarProximo, FinalizarAtendimento...)
│   ├── dto                 # Records de request e response
│   └── exception           # ApplicationException
└── infrastructure          # Detalhes técnicos
    ├── entity              # Entidades JPA
    ├── mapper              # Conversão domínio ↔ entidade
    ├── repository          # Implementações dos repositórios com Spring Data JPA
    ├── exception           # InfrastructureException
    └── web
        ├── http            # Controllers REST
        └── exception       # GlobalExceptionHandler
```

**Decisões principais**

- O **modelo de domínio é separado das entidades JPA**. Os mappers convertem um no outro, então as regras não dependem do banco.
- Os **itens do atendimento** (`ItemAtendimento`) têm identidade própria e são mapeados como `@OneToMany` com `cascade` e `orphanRemoval` a partir do `Atendimento`.
- O domínio **não tem setters públicos**: o estado só muda por métodos de negócio (`alterarNome()`, `alterarCategoria()`, `iniciarAtendimento()`), que validam a regra antes. A lista de itens é devolvida como cópia imutável.
- As **transições de estado ficam na própria entidade**. Exemplo: `Atendimento.iniciarAtendimento()` só aceita clientes com status `AGUARDANDO_FILA`, e `Produto.baixarEstoque()` impede estoque negativo.
- Cada camada tem a **sua própria exceção**, e o handler global decide o status HTTP.

---

## 🔗 Endpoints

### Clientes e fila — `/cliente`, `/atendimento`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/cliente` | Cadastra o cliente e o coloca na fila (`201 Created`) |
| `GET` | `/cliente` | Lista os clientes |
| `GET` | `/cliente/{id}` | Busca um cliente |
| `PUT` | `/cliente/{id}` | Altera o nome do cliente |
| `GET` | `/atendimento` | Lista os atendimentos |
| `GET` | `/atendimento/atual` | Retorna o cliente em atendimento |
| `GET` | `/atendimento/cancelados` | Lista os atendimentos cancelados |
| `PUT` | `/atendimento/chamar-proximo` | Chama o próximo da fila |
| `PUT` | `/atendimento/{id}/adiciona-produto` | Adiciona um produto ao atendimento e baixa o estoque |
| `DELETE` | `/atendimento/{id}/item/{itemId}` | Remove um item do atendimento e devolve a quantidade ao estoque |
| `PUT` | `/atendimento/{id}/cancelar` | Cancela um atendimento que ainda está na fila |
| `DELETE` | `/atendimento/{id}` | Exclui um atendimento |

### Finalização e pagamentos — `/atendimento/finalizar`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/atendimento/finalizar` | Finaliza o atendimento em andamento, soma o valor dos itens e registra o pagamento (`201 Created`) |
| `GET` | `/atendimento/finalizar` | Lista todos os pagamentos |
| `GET` | `/atendimento/finalizar/{id}` | Busca um pagamento pelo ID do pagamento |

### Produtos — `/produto`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/produto` | Lista os produtos |
| `GET` | `/produto/{id}` | Busca um produto |
| `POST` | `/produto` | Cadastra um produto (`201 Created`) |
| `PUT` | `/produto/{id}` | Altera nome, valor, quantidade e categoria do produto |
| `DELETE` | `/produto/{id}` | Exclui um produto |

### Categorias — `/categoria`

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/categoria` | Lista as categorias |
| `GET` | `/categoria/{id}` | Busca uma categoria |
| `POST` | `/categoria` | Cadastra uma categoria (`201 Created`) |
| `PUT` | `/categoria/{id}` | Altera uma categoria |
| `DELETE` | `/categoria/{id}` | Exclui uma categoria |

---

## 📨 Exemplos

**Cadastrar cliente (entra na fila)** — `POST /cliente`

```json
{ "nome": "João" }
```

**Cadastrar produto** — `POST /produto`

```json
{
  "nome": "Pomada modeladora",
  "valor": 35.0,
  "quantidade": 10,
  "categoriaId": "3f2a9c1e-5b7d-4e8a-9c21-7d4e5f6a8b90"
}
```

**Adicionar produto ao atendimento** — `PUT /atendimento/{id}/adiciona-produto`

```json
{ "produtoId": "8b1d2c3e-4f5a-6b7c-8d9e-0f1a2b3c4d5e", "quantidade": 1 }
```

**Chamar o próximo** — `PUT /atendimento/chamar-proximo` → `200 OK`

```json
{
  "id": "c7e1f0a2-3b4c-4d5e-8f9a-0b1c2d3e4f5a",
  "nomeCliente": "João",
  "dataChegada": "12/12/2026 14:02:11",
  "inicioAtendimento": "12/12/2026 14:20:45",
  "terminioAtendimento": null,
  "status": "ATENDIMENTO_EM_ANDAMENTO",
  "itens": [],
  "valorTotal": 0.0
}
```

**Consultar o atendimento com os itens** — `GET /atendimento/atual` → `200 OK`

```json
{
  "id": "c7e1f0a2-3b4c-4d5e-8f9a-0b1c2d3e4f5a",
  "nomeCliente": "João",
  "dataChegada": "12/12/2026 14:02:11",
  "inicioAtendimento": "12/12/2026 14:20:45",
  "terminioAtendimento": null,
  "status": "ATENDIMENTO_EM_ANDAMENTO",
  "itens": [
    {
      "id": "1a2b3c4d-5e6f-4a7b-8c9d-0e1f2a3b4c5d",
      "produtoId": "8b1d2c3e-4f5a-6b7c-8d9e-0f1a2b3c4d5e",
      "quantidade": 2,
      "valorUnitario": 35.0,
      "subTotal": 70.0
    }
  ],
  "valorTotal": 70.0
}
```

**Finalizar com pagamento** — `POST /atendimento/finalizar`

```json
{ "formaPagamento": "PIX" }
```

Resposta → `201 Created`

```json
{
  "atendimentoId": "c7e1f0a2-3b4c-4d5e-8f9a-0b1c2d3e4f5a",
  "pagamentoId": "5d6e7f80-9a1b-4c2d-8e3f-4a5b6c7d8e9f",
  "nomeCliente": "João",
  "dataChegada": "12/12/2026 14:02:11",
  "inicioAtendimento": "12/12/2026 14:20:45",
  "terminioAtendimento": "12/12/2026 14:51:03",
  "status": "ATENDIMENTO_FINALIZADO",
  "itens": [
    {
      "id": "1a2b3c4d-5e6f-4a7b-8c9d-0e1f2a3b4c5d",
      "produtoId": "8b1d2c3e-4f5a-6b7c-8d9e-0f1a2b3c4d5e",
      "quantidade": 2,
      "valorUnitario": 35.0,
      "subTotal": 70.0
    }
  ],
  "valorTotal": 70.0,
  "formaPagamento": "PIX"
}
```

Use o `pagamentoId` para buscar o pagamento em `GET /atendimento/finalizar/{id}`. Se o cliente não consumiu produtos, `itens` vem vazio e o `valorTotal` é `0`.

**Listar os pagamentos** — `GET /atendimento/finalizar` → `200 OK`

Devolve uma lista em que cada pagamento tem o mesmo formato da resposta acima.

**Remover um item do atendimento** — `DELETE /atendimento/{id}/item/{itemId}` → `200 OK`

O `itemId` é o `id` de cada item na lista `itens`. A resposta é o atendimento atualizado, e a quantidade removida volta para o estoque do produto.

> Os IDs e horários acima são apenas exemplos.

---

## ⚠️ Tratamento de erros

| Exceção | Status | Quando acontece |
|---|---|---|
| `MethodArgumentNotValidException` | `400 Bad Request` | Campo inválido no request (ex.: nome em branco, quantidade menor ou igual a 0) |
| `DomainException` | `400 Bad Request` | Regra de negócio violada (ex.: chamar quem não está na fila, estoque insuficiente, confirmar um pagamento duas vezes) |
| `ApplicationException` | `404 Not Found` | Recurso não encontrado (ex.: produto, atendimento ou pagamento inexistente) |
| `InfrastructureException` | `404 Not Found` | Falha ao localizar o registro no banco |
| `DataIntegrityViolationException` | `409 Conflict` | Conflito no banco (ex.: excluir uma categoria que tem produtos) |
| `Exception` | `500 Internal Server Error` | Erro inesperado (retorna uma mensagem genérica) |

Todos os erros voltam no **mesmo formato JSON** (`ErroResponse`), montado por um único método do `GlobalExceptionHandler`:

```json
{
  "dataHora": "16/12/2026 11:53:44",
  "status": 400,
  "erro": "Bad Request",
  "mensagem": "So e Possivel Chamar Cliente que esta na Fila!",
  "caminho": "/atendimento/chamar-proximo"
}
```

Quando a falha é de validação, a `mensagem` lista cada campo com o seu erro:

```json
{
  "dataHora": "18/12/2026 10:15:02",
  "status": 400,
  "erro": "Bad Request",
  "mensagem": "nome: Nome é Obrigatorio; valor: Valor Tem Que Ser Maior Que 0",
  "caminho": "/produto"
}
```

Nos erros `409` e `500`, a mensagem é genérica, para não expor detalhes internos do banco ou do servidor.

---

## ▶️ Como rodar

**Pré-requisito:** Java 25. Por padrão, a aplicação sobe com o perfil `test`, que usa o banco **H2 em memória**: não precisa instalar nada, mas os dados são apagados quando ela para.

```bash
# 1. Clone o repositório
git clone https://github.com/thiagohenriquebdev/BarbeariaAPI-Arquitetura-DDD.git
cd BarbeariaAPI-Arquitetura-DDD

# 2. Rode a aplicação
./mvnw spring-boot:run        # Linux/Mac
mvnw.cmd spring-boot:run      # Windows
```

**Para usar o MySQL** e manter os dados, deixe o MySQL rodando na porta `3307` com um banco chamado `barbearia`, ajuste usuário e senha em `src/main/resources/application.properties` e ative um perfil diferente de `test`:

```bash
# Linux/Mac
SPRING_PROFILES_ACTIVE=mysql ./mvnw spring-boot:run

# Windows (PowerShell)
$env:SPRING_PROFILES_ACTIVE="mysql"; ./mvnw.cmd spring-boot:run
```

A API sobe em `http://localhost:8080`. As tabelas são criadas automaticamente (`ddl-auto=update`). Para testar, abra o **Swagger** em `http://localhost:8080/swagger-ui.html` ou use o Postman/Insomnia com os exemplos acima.

---

## 🧪 Testes

Os testes usam **JUnit 5**, **AssertJ** e **Mockito**. Os de repositório rodam com o banco **H2 em memória** (perfil `test`, configurado em `application-test.properties`), então não é preciso ter o MySQL rodando.

- **Domínio** (`AtendimentoTest`, `ItemAtendimentoTest`, `PagamentoTest`, `CategoriaTest`, `ClienteTest`, `ProdutoTest`): criação das entidades e regras como iniciar, finalizar e cancelar o atendimento, adicionar e remover produtos, baixar o estoque e confirmar o pagamento. Também testam o que deve ser barrado, como confirmar um pagamento duas vezes ou excluir um atendimento com produtos.
- **Casos de uso** (`AtendimentoServiceTest`, `CategoriaServiceTest`, `ClienteServiceTest`, `PagamentoServiceTest`, `ProdutoServiceTest`): com os repositórios simulados pelo Mockito, testam os cadastros e o fluxo do atendimento: chamar o próximo, cancelar, excluir, finalizar com pagamento, e adicionar e remover produtos, conferindo a baixa e a devolução do estoque. Nos cenários de erro (cadeira ocupada, ninguém em atendimento e estoque insuficiente), conferem a mensagem e que nada foi salvo.
- **Repositórios** (`AtendimentoRepositoryTest`, `PagamentoRepositoryTest`, `CategoriaRepositoryTest`, `ClienteRepositoryTest`, `ProdutoRepositoryTest`): salvar e buscar com `@DataJpaTest`, passando pelos mappers. Os de atendimento, categoria, cliente e produto também testam a exclusão.

```bash
./mvnw test        # Linux/Mac
mvnw.cmd test      # Windows
```

---

## 🗺️ Próximos passos

- [x] Mapear o relacionamento `Atendimento` → `ItemAtendimento` (`@OneToMany` / `@ManyToOne`)
- [x] Gravar os itens do atendimento ao salvar
- [x] Somar o valor total dos itens na finalização com pagamento
- [x] Bean Validation nos requests (`@Valid`, `@NotBlank`, `@Positive`)
- [x] Respostas de erro em JSON padronizado (`ErroResponse`)
- [x] `201 Created` nos endpoints de cadastro
- [x] Remover produto do atendimento com devolução ao estoque
- [x] Documentação com Swagger (springdoc-openapi)
- [x] Testes do domínio e dos repositórios com JUnit 5 e H2
- [x] Valores em `BigDecimal`
- [x] Domínio sem setters públicos e sem anotações do JPA
- [x] Testes dos casos de uso de cadastro com Mockito
- [x] Listar pagamentos e buscar por ID
- [x] Testes de domínio e de repositório do atendimento e do pagamento
- [x] Testes dos casos de uso de atendimento com Mockito (chamar, cancelar, excluir, adicionar e remover produto)
- [x] Testes da finalização com pagamento e dos cenários de erro com Mockito (cadeira ocupada, ninguém em atendimento e estoque insuficiente)
- [ ] Testes da ordem da fila e do atendimento com itens no banco
- [ ] Testes dos controllers com MockMvc
- [ ] `docker-compose` com o MySQL

---

## 👨‍💻 Autor

**Thiago Henrique** — estudante de Ciência da Computação (UNIP), focado em Back-end Java.

[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/thiagohenriquedev)
[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/thiagohenriquebdev)
