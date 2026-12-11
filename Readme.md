# 📚 API de Gestão de Cursos e Matrículas

API RESTful desenvolvida em Java com Spring Boot para o gerenciamento completo de **Alunos**, **Cursos** e **Matrículas**, utilizando banco de dados SQLite e documentação interativa via Swagger/OpenAPI.

---

## 🚀 Tecnologias Utilizadas

* **Java 25**
* **Spring Boot 4.2.0** (Spring Web, Spring Data JPA, Bean Validation)
* **SQLite** (com Hibernate Community Dialects)
* **SpringDoc OpenAPI (Swagger UI)**
* **Maven**
* **Bruno** (Coleção de testes de API incluída na pasta `Api_Matriculas`)

---

## ⚙️ Como Executar o Projeto

1. **Clone o repositório:**
   ```bash
   git clone https://github.com
   cd cursos
   ```

2. **Banco de Dados:**
   * O arquivo do banco SQLite já está configurado em `bancoDados/db_cursos.db`.
   * Certifique-se de que o caminho no arquivo `src/main/resources/application.properties` corresponde ao diretório onde você salvou o projeto.

3. **Execute a aplicação:**
   * Pelo IntelliJ IDEA, execute a classe `CursosApplication.java`.
   * Ou via terminal com o Maven Wrapper:
     ```bash
     ./mvnw spring-boot:run
     ```

4. **Acesse a Documentação (Swagger):**
   * Com a aplicação rodando, abra no navegador:
     `http://localhost:8080/swagger-ui/index.html`

---

## 📌 Endpoints da API

### 👨‍🎓 Alunos (`/v1/api/alunos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/v1/api/alunos` | Cadastra um novo aluno. |
| `GET` | `/v1/api/alunos` | Lista todos os alunos cadastrados. |
| `GET` | `/v1/api/alunos/{id}` | Busca um aluno específico pelo ID. |
| `GET` | `/v1/api/alunos/nome?nome={texto}` | Busca alunos cujo nome começa com o texto informado (ignora maiúsculas/minúsculas). |
| `PUT` | `/v1/api/alunos` | Atualiza os dados de um aluno existente (requer `id` no corpo JSON). |
| `DELETE` | `/v1/api/alunos/{id}` | Remove um aluno do sistema pelo ID (retorna `204 No Content`). |

**Exemplo de JSON (`POST`):**
```json
{
  "nome": "Miguel Bueno",
  "email": "miguel@email.com"
}
```

---

### 📖 Cursos (`/v1/api/cursos`)

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/v1/api/cursos` | Cadastra um novo curso. |
| `GET` | `/v1/api/cursos` | Lista todos os cursos (ativos e inativos). |
| `GET` | `/v1/api/cursos/{id}` | Busca um curso específico pelo ID. |
| `GET` | `/v1/api/cursos/titulo?titulo={texto}` | Busca cursos cujo título começa com o texto informado (ignora maiúsculas/minúsculas). |
| `GET` | `/v1/api/cursos/ativos` | Lista apenas os cursos com status ativo (`true`). |
| `GET` | `/v1/api/cursos/inativos` | Lista apenas os cursos com status inativo (`false`). |
| `GET` | `/v1/api/cursos/horaria-menor?cargaHoraria={horas}` | Filtra cursos com carga horária menor ou igual (`<=`) ao valor informado. |
| `GET` | `/v1/api/cursos/horario-maior?cargaHoraria={horas}` | Filtra cursos com carga horária maior ou igual (`>=`) ao valor informado. |
| `PUT` | `/v1/api/cursos` | Atualiza os dados de um curso existente (requer `id` no corpo JSON). |
| `DELETE` | `/v1/api/cursos/{id}` | Remove um curso do sistema pelo ID (retorna `204 No Content`). |

**Exemplo de JSON (`POST`):**
```json
{
  "titulo": "Desenvolvimento Backend com Java",
  "cargaHoraria": 60,
  "ativo": true
}
```

---

### 📝 Matrículas (`/v1/api/matriculas`)

> **Regra de Negócio:** Não é permitido cadastrar ou atualizar uma matrícula vinculada a um curso com status inativo (`ativo = false`).

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| `POST` | `/v1/api/matriculas` | Realiza a matrícula de um aluno em um curso ativo. |
| `GET` | `/v1/api/matriculas` | Lista todas as matrículas registradas. |
| `GET` | `/v1/api/matriculas/{id}` | Busca os detalhes de uma matrícula específica pelo ID. |
| `PUT` | `/v1/api/matriculas` | Atualiza uma matrícula existente (requer `id` no corpo JSON). |
| `DELETE` | `/v1/api/matriculas/{id}` | Cancela/remove uma matrícula pelo ID (retorna `204 No Content`). |

**Exemplo de JSON (`POST`):**
```json
{
  "dataMatricula": "2026-12-11",
  "aluno": 1,
  "curso": 1
}
```

---

## 🧪 Coleção de Testes (Bruno)

A pasta `Api_Matriculas/` na raiz deste repositório contém toda a coleção de requisições pronta para ser importada e testada diretamente no cliente HTTP **Bruno**.

---

## 👨‍💻 Autor

Desenvolvido por **Miguel**.

> *"O ciclo da vida e da morte continua. Nós viveremos, eles morrerão."* — **Nasus**
