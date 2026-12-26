# Task Manager API

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?logo=springboot&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-9.x-02303A?logo=gradle&logoColor=white)
![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)

API RESTful de gerenciamento de tarefas desenvolvida em **Java 25** com **Spring Boot**, seguindo princípios de **Arquitetura Limpa (Clean Architecture)** com separação clara entre as camadas de domínio, aplicação e infraestrutura.

---

## Sumário

- [Funcionalidades](#funcionalidades)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura do Projeto](#arquitetura-do-projeto)
- [Pré-requisitos](#pré-requisitos)
- [Como Executar](#como-executar)
- [Endpoints da API](#endpoints-da-api)
- [Status das Tarefas](#status-das-tarefas)
- [Validações e Tratamento de Erros](#validações-e-tratamento-de-erros)
- [Testes](#testes)
- [Licença](#licença)

---

## Funcionalidades

- Criar uma nova tarefa com título e descrição opcional
- Listar todas as tarefas cadastradas
- Buscar uma tarefa específica por ID (UUID)
- Atualizar parcialmente uma tarefa (título, descrição e/ou status)
- Remover uma tarefa pelo ID
- Validação automática de dados de entrada com **Jakarta Validation**
- Tratamento global de exceções com respostas HTTP adequadas

> **Observação:** Atualmente o projeto utiliza um repositório em memória (`InMemoryTaskRepositoryImpl`). Os dados são perdidos ao reiniciar a aplicação.

---

## Tecnologias Utilizadas

- **Java 25**
- **Spring Boot 4.2.1**
  - `spring-boot-starter-web` (API REST)
  - `spring-boot-starter-validation` (validação de requisições)
  - `spring-boot-starter-test` (testes automatizados)
- **Lombok** (redução de código boilerplate)
- **Spring REST Docs / Asciidoctor** (suporte à documentação de API)
- **Gradle** (gerenciamento de build e dependências)

---

## Arquitetura do Projeto

O código está organizado em três camadas principais dentro de `src/main/java/dio/taskmanager`:

```text
dio.taskmanager
├── TaskmanagerApplication.java       # Classe principal Spring Boot
├── domain/                           # Regras de negócio e contratos
│   ├── Task.java                     # Entidade principal
│   ├── TaskId.java                   # Value Object para identificador (UUID)
│   ├── TaskStatus.java               # Enum de status da tarefa
│   ├── TaskRepository.java           # Interface do repositório
│   └── TaskNotFoundException.java    # Exceção de domínio
├── application/                      # Casos de uso (Use Cases)
│   ├── CreateTaskUseCase.java
│   ├── GetTaskUseCase.java
│   ├── GetTaskByIdUseCase.java
│   ├── UpdateTaskUseCase.java
│   ├── DeleteTaskUseCase.java
│   ├── input/                        # DTOs de entrada
│   │   ├── CreateTaskInput.java
│   │   └── UpdateTaskInput.java
│   └── output/                       # DTOs de saída
│       └── TaskOutput.java
└── infrastructure/                   # Implementações externas e HTTP
    └── repository/
        ├── InMemoryTaskRepositoryImpl.java
        └── http/
            ├── TaskController.java
            ├── GlobalExceptionHandler.java
            ├── request/
            │   ├── CreateTaskRequest.java
            │   └── UpdateTaskRequest.java
            └── response/
                └── TaskResponse.java
```

---

## Pré-requisitos

- **JDK 25** instalado e configurado no `PATH`
- **Git** (opcional, para clonar o repositório)

Não é necessário instalar o Gradle separadamente, pois o projeto inclui o **Gradle Wrapper** (`./gradlew` / `gradlew.bat`).

---

## Como Executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/HerbellaDev/Projeto-taskmanager-Java.git
   cd Projeto-taskmanager-Java
   ```

2. Execute a aplicação com o Gradle Wrapper:
   - **Linux / macOS:**
     ```bash
     ./gradlew bootRun
     ```
   - **Windows:**
     ```bat
     gradlew.bat bootRun
     ```

3. A API estará disponível em:
   ```
   http://localhost:8080/tasks
   ```

---

## Endpoints da API

| Método | Endpoint | Descrição | Status de Sucesso |
| :--- | :--- | :--- | :--- |
| `POST` | `/tasks` | Cria uma nova tarefa | `201 Created` |
| `GET` | `/tasks` | Lista todas as tarefas | `200 OK` |
| `GET` | `/tasks/{id}` | Busca uma tarefa por ID (UUID) | `200 OK` |
| `PATCH` | `/tasks/{id}` | Atualiza parcialmente uma tarefa | `200 OK` |
| `DELETE` | `/tasks/{id}` | Remove uma tarefa | `204 No Content` |

### Exemplos de Uso

#### Criar tarefa — `POST /tasks`

**Requisição:**
```json
{
  "title": "Estudar Spring Boot",
  "description": "Revisar conceitos de Clean Architecture e REST"
}
```

**Resposta (`201 Created`):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "title": "Estudar Spring Boot",
  "description": "Revisar conceitos de Clean Architecture e REST",
  "status": "PENDING"
}
```

#### Atualizar tarefa — `PATCH /tasks/{id}`

Todos os campos são opcionais no `PATCH`.

**Requisição:**
```json
{
  "status": "COMPLETED"
}
```

#### Remover tarefa — `DELETE /tasks/{id}`

Retorna `204 No Content` sem corpo na resposta.

---

## Status das Tarefas

Os valores aceitos pelo enum `TaskStatus` são:

- `PENDING` — Status inicial ao criar uma tarefa
- `IN_PROGRESS` — Tarefa em andamento
- `COMPLETED` — Tarefa concluída

---

## Validações e Tratamento de Erros

Na criação de tarefas (`POST /tasks`):
- `title`: obrigatório, não pode ser vazio ou composto apenas por espaços, entre **3 e 100 caracteres**.
- `description`: opcional, máximo de **500 caracteres**.

Respostas de erro tratadas pelo `GlobalExceptionHandler`:
- **`400 Bad Request`**: retornado quando os dados enviados falham na validação, com um objeto JSON mapeando cada campo à sua mensagem de erro.
- **`404 Not Found`**: retornado quando a tarefa solicitada não é encontrada (`TaskNotFoundException`).

---

## Testes

Para rodar os testes automatizados do projeto:

- **Linux / macOS:**
  ```bash
  ./gradlew test
  ```
- **Windows:**
  ```bat
  gradlew.bat test
  ```

---

## Licença

Este projeto está licenciado sob a licença **MIT**. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
