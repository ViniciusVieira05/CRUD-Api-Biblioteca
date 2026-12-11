# API Biblioteca — Projeto Integrador Full Stack

IFPI Campus Corrente | ADS — Módulo IV | Programação para Internet II | Prof. Misael Costa Júnior

**Grupo:** Vinicius Vieira, Marina Santos, Klesly Rocha

## 1. Sobre o projeto

**Nome da aplicação:** API Biblioteca

**Finalidade:** gerenciar o acervo de uma pequena biblioteca: cadastrar, consultar, atualizar e remover livros e controlar quais deles estão disponíveis para empréstimo. Este back-end será a base da interface web em React das próximas aulas.

**Entidade:** `Livro` (tabela `livros`)

| Atributo        | Tipo Java | Descrição                              |
|-----------------|-----------|----------------------------------------|
| `id`            | `Long`    | Identificador gerado automaticamente   |
| `titulo`        | `String`  | Título do livro                        |
| `autor`         | `String`  | Nome do autor                          |
| `genero`        | `String`  | Gênero literário (Romance, Fantasia…)  |
| `anoPublicacao` | `Integer` | Ano de publicação                      |
| `disponivel`    | `Boolean` | Se o livro está disponível para empréstimo |

**Recurso da API:** `/livros`

**Tecnologias:** Java 21, Spring Boot 3.5, Spring Data JPA, PostgreSQL, Maven.

## 2. Como executar

1. Instale Java 21, Maven, PostgreSQL e pgAdmin.
2. No pgAdmin, crie o banco `biblioteca` (Databases > Create > Database) ou execute:
   ```sql
   CREATE DATABASE biblioteca;
   ```
3. Abra a pasta que contém o `pom.xml` no IntelliJ IDEA e aguarde o Maven carregar.
4. Informe a senha do PostgreSQL **sem colocá-la no código**. Escolha uma opção:
   - defina as variáveis de ambiente `DB_USER` e `DB_PASSWORD` (no IntelliJ: Run > Edit Configurations > Environment variables: `DB_PASSWORD=sua_senha`); ou
   - troque `SUA_SENHA` em `src/main/resources/application.properties` apenas localmente e **não faça commit** dessa alteração.
5. Na raiz do projeto, execute:
   ```bash
   mvn spring-boot:run
   ```
   Ou execute a classe `ApiProjetoApplication` pelo IntelliJ. A API sobe em `http://localhost:8080`.

A tabela `livros` é criada automaticamente (`spring.jpa.hibernate.ddl-auto=update`).

## 3. Endpoints

| RF   | Método | Endpoint                          | Descrição                       | Respostas          |
|------|--------|-----------------------------------|---------------------------------|--------------------|
| RF01 | POST   | `/livros`                         | Cadastrar livro                 | 201                |
| RF02 | GET    | `/livros`                         | Listar todos os livros          | 200                |
| RF03 | GET    | `/livros/{id}`                    | Consultar livro por ID          | 200 / 404          |
| RF04 | PUT    | `/livros/{id}`                    | Atualizar livro                 | 200 / 404          |
| RF05 | DELETE | `/livros/{id}`                    | Excluir livro                   | 204 / 404          |
| RF06 | GET    | `/livros/busca?titulo={texto}`    | Buscar por parte do título      | 200                |
| RF06 | GET    | `/livros/genero/{genero}`         | Filtrar por gênero              | 200                |
| RF06 | GET    | `/livros/disponiveis`             | Listar livros disponíveis       | 200                |

## 4. Exemplos de JSON

**POST /livros** (corpo da requisição):
```json
{
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "genero": "Romance",
  "anoPublicacao": 1899,
  "disponivel": true
}
```

Resposta (201 Created):
```json
{
  "id": 1,
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "genero": "Romance",
  "anoPublicacao": 1899,
  "disponivel": true
}
```

Outros registros para testar:
```json
{ "titulo": "O Hobbit", "autor": "J. R. R. Tolkien", "genero": "Fantasia", "anoPublicacao": 1937, "disponivel": true }
```
```json
{ "titulo": "Vidas Secas", "autor": "Graciliano Ramos", "genero": "Romance", "anoPublicacao": 1938, "disponivel": false }
```

**PUT /livros/1** (envie todos os atributos):
```json
{
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "genero": "Romance",
  "anoPublicacao": 1899,
  "disponivel": false
}
```

## 5. Testes e verificação

A coleção `Projeto_Integrador.postman_collection.json` pode ser importada no Postman (File > Import) e já tem todas as requisições, inclusive os testes com um ID inexistente (`/livros/9999`), que devem retornar 404.

Para conferir os dados no pgAdmin, abra o Query Tool do banco `biblioteca` e execute:
```sql
SELECT * FROM livros;
```

Depois de cadastrar, atualizar e excluir, reinicie a API e liste novamente para confirmar que os registros restantes continuam salvos.

## 6. Estrutura do código

```
src/main/java/br/edu/ifpi/projeto
├── ApiProjetoApplication.java   # classe principal
├── model/Livro.java             # entidade JPA (tabela livros)
├── repository/LivroRepository.java  # acesso ao banco (JpaRepository + consultas do RF06)
├── service/LivroService.java    # regras de negócio
└── controller/LivroController.java  # endpoints REST /livros
```

## 7. Funcionalidades pendentes

Todos os requisitos (RF01 a RF06) foram implementados. Ideias para as próximas aulas: validação dos campos obrigatórios e paginação da listagem.

## 8. Problemas comuns

- **Connection refused:** confira se o serviço do PostgreSQL está rodando e a porta (5432).
- **Password authentication failed:** confira o usuário e a senha.
- **Database "biblioteca" does not exist:** crie o banco no pgAdmin.
- **Port 8080 already in use:** encerre a outra aplicação ou altere `server.port`.
