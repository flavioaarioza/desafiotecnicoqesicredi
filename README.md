# Projeto de Testes Automatizados - Desafio Sicred

## Descrição

Projeto de testes automatizados de API REST utilizando Java, RestAssured e JUnit 5 para validação dos endpoints da API DummyJSON. O projeto contém testes funcionais, de contrato, de integração e validações de regras de negócio.

## Tecnologias Utilizadas

- **Java 11+**
- **Maven** - Gerenciamento de dependências
- **RestAssured 5.4.0** - Framework para testes de API REST
- **JUnit 5.10.1** - Framework de testes unitários
- **Hamcrest** - Biblioteca de matchers para assertions

## 📁 Estrutura do Projeto
```
projeto-testes-api/
│
├── pom.xml
│
└── src/
    └── test/
        └── java/
            └── br/
                └── com/
                    └── tests/
                        ├── config/
                        │   └── BaseTest.java
                        └── api/
                            ├── authenticatedProductsTest.java
                            ├── createProductTest.java
                            ├── getAllProductsTest.java
                            ├── getProductByIdTest.java
                            ├── searchUserAuthenticationTest.java
                            ├── statusSchemaTest.java
                            ├── statusTest.java
                            ├── tokenExtractionTest.java
```

## Pré-requisitos

- Java JDK 11 ou superior
- Maven 3.6 ou superior
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Instalação

1. Clone o repositório:
```bash
git clone https://github.com/flavioaarioza/desafiotecnicoqesicredi.git
cd desafiotecnicoqesicredi
```

2. Instale as dependências:
```bash
mvn clean install
```

## Cenários de Teste

### 1. Status da Aplicação

**Classe:** `TestStatusTest`

**Endpoint:** `GET /test`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveRetornarStatus200 | Deve retornar status 200 OK |

---

### 2. Buscar Usuários para Autenticação

**Classe:** `SearchUserAuthenticationTest`

**Endpoint:** `GET /users`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveBuscarUsuarioPorUsernameAtuny0 | Busca usuário por username |

---

### 3. Criação de token para Autenticação

**Classe:** `TokenExtractionTest`

**Endpoint:** `POST /auth/login`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveExtrairTokenAposAutenticacao | Deve extrair token após autenticação |

---

### 4. Buscar produtos com autenticação

**Classe:** `AuthenticatedProductsTest`

**Endpoint:** `GET /auth/products`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveRetornarListaDeProdutos | Deve retornar lista de produtos |

---

### 5. Criação de produto

**Classe:** `CreateProductTest`

**Endpoint:** `POST /products/add`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveCriarProdutoComSucessoERetornarStatus201 | Deve criar produto com sucesso e retornar status 201 |

---

### 6. Buscar todos os produtos

**Classe:** `GetAllProductsTest`

**Endpoint:** `GET /products`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveRetornarListaDeProdutos | Deve retornar lista de produtos |

---

### 7. Busca apenas um produto por id

**Classe:** `GetProductByIdTest`

**Endpoint:** `GET /products/{id}`

| # | Cenário de Teste | Descrição |
|---|------------------|-----------|
| CT001 | deveRetornarProdutoComIdCorreto | Deve retornar produto com ID correto |

---

## Autor

**Flavio Arioza** - QA Automation Engineer
