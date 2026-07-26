# 📋 Client API — Cadastro de Clientes

API REST para cadastro, listagem, atualização, exclusão e busca de clientes, desenvolvida com **Java 17** e **Quarkus**.

Projeto criado como estudo prático de desenvolvimento backend com Quarkus, cobrindo desde a modelagem da entidade até tratamento de erros, documentação automática e testes de integração.

## 🚀 Tecnologias

- **Java 17**
- **Quarkus 3.15** (RESTEasy Reactive + Jackson)
- **Hibernate ORM com Panache**
- **MySQL 8**
- **Bean Validation** (Hibernate Validator)
- **Maven**
- **SmallRye OpenAPI / Swagger UI**
- **JUnit 5 + REST Assured** (testes de integração)

## 📦 Estrutura do projeto

```
src/main/java/br/com/amanda/
├── model/       → Entidade JPA (Cliente)
├── repository/  → Repositório Panache
├── service/     → Regras de negócio
├── resource/    → Endpoints REST (Controller)
├── dto/         → Objetos de resposta (erro padronizado)
└── exception/   → Tratamento global de exceções

src/main/resources/
└── application.properties

src/test/java/br/com/amanda/
└── ClienteResourceTest.java   → Testes de integração do CRUD
```

## 📡 Endpoints

| Método | Rota                  | Descrição              |
|--------|------------------------|--------------------------|
| POST   | `/api/clientes`        | Cadastrar cliente        |
| GET    | `/api/clientes`        | Listar todos os clientes |
| GET    | `/api/clientes/{id}`   | Buscar cliente por ID    |
| PUT    | `/api/clientes/{id}`   | Atualizar cliente        |
| DELETE | `/api/clientes/{id}`   | Excluir cliente          |

## 🔄 Trabalho com JSON

Toda a comunicação da API é feita em formato **JSON**, tanto na entrada quanto na saída:

- **Serialização/desserialização automática** dos objetos `Cliente` via Jackson (`quarkus-rest-jackson`), convertendo entre JSON e objetos Java em todas as requisições e respostas
- **Validação de payloads JSON** de entrada com Bean Validation (`@NotBlank`, `@Email`), rejeitando dados malformados antes de persistir
- **Respostas de erro padronizadas em JSON** (via `ExceptionMapper` customizado), garantindo que qualquer consumidor da API — outro sistema, front-end, ou serviço externo — receba um formato consistente e previsível, tanto em sucesso quanto em falha
- **Documentação da API em OpenAPI/JSON** (Swagger), permitindo que outras equipes ou sistemas entendam o contrato de integração sem precisar ler o código-fonte

### Exemplo de requisição — Cadastrar cliente

**POST** `/api/clientes`

```json
{
  "nome": "Maria da Silva",
  "email": "maria@teste.com",
  "telefone": "63999998888"
}
```

**Resposta (201 Created):**

```json
{
  "id": 1,
  "nome": "Maria da Silva",
  "email": "maria@teste.com",
  "telefone": "63999998888"
}
```

## ⚠️ Tratamento de erros

Erros são retornados em formato JSON padronizado:

```json
{
  "status": 404,
  "mensagem": "Cliente com id 99 não encontrado",
  "timestamp": "2026-07-26T15:00:00"
}
```

- `404` — cliente não encontrado
- `400` — erro de validação de campos (formato próprio do Quarkus, com `field` e `message` por campo)
- `500` — erro interno inesperado

## 🗄️ Banco de dados

O projeto utiliza **MySQL local** (não requer Docker).

1. Instale o [MySQL Server 8.0](https://dev.mysql.com/downloads/installer/)
2. Crie o banco:
   ```sql
   CREATE DATABASE cliente_db;
   ```
3. O Hibernate cria e atualiza as tabelas automaticamente na primeira execução (`quarkus.hibernate-orm.database.generation=update`)

## ⚙️ Configuração

A senha do banco não fica exposta no código — é lida de uma variável de ambiente:

```properties
quarkus.datasource.password=${DB_PASSWORD}
```

Antes de rodar o projeto, defina a variável no seu ambiente (Windows/PowerShell):

```powershell
[System.Environment]::SetEnvironmentVariable("DB_PASSWORD", "sua_senha_aqui", "User")
```

*(feche e abra o terminal/IDE depois de definir, para que a variável seja carregada)*

## ▶️ Executando o projeto

```powershell
.\mvnw.cmd quarkus:dev
```

A API sobe em `http://localhost:8080`.

## 📖 Documentação interativa (Swagger)

Com a aplicação rodando, acesse:

```
http://localhost:8080/q/swagger-ui
```

Todos os endpoints ficam disponíveis para teste direto pelo navegador.

## 🧪 Testes automatizados

O projeto possui testes de integração cobrindo o CRUD completo (cadastrar, listar, buscar, atualizar, excluir e validação de erro 404).

```powershell
.\mvnw.cmd test
```

## 📝 Aprendizados do projeto

Durante o desenvolvimento, este projeto passou por:
- Configuração de ambiente Java/Quarkus do zero
- Modelagem de entidade com Hibernate ORM Panache
- Separação em camadas (Resource → Service → Repository)
- Tratamento de erros customizado com `ExceptionMapper`
- Documentação automática via OpenAPI/Swagger
- Testes de integração com REST Assured, incluindo debugging de falhas reais (conflitos de dados únicos, tipagem de resposta)
- Boas práticas de segurança (variáveis de ambiente para credenciais)

---
Desenvolvido por Amanda Matias.