# Sistema de Cadastro de Alunos

Aplicação web desenvolvida com Spring Boot e Thymeleaf para gerenciamento de alunos, com CRUD completo e filtros por status.

## Tecnologias

- Java 21
- Spring Boot 4.0.3
- Thymeleaf
- Maven
- Bean Validation (Jakarta Validation)

## Como Executar

### Pré-requisitos

- Java 21 instalado e configurado no PATH
- Maven instalado (ou use o wrapper `./mvnw` — não precisa instalar nada)

### Passos

```bash
# 1. Clone o repositório
git clone <url-do-repositorio>
cd alunos-app

# 2. Execute com o Maven Wrapper (recomendado)
./mvnw spring-boot:run

# Ou com Maven instalado
mvn spring-boot:run
```

> **Windows:** use `mvnw.cmd spring-boot:run`

A aplicação inicia na porta **8080**.
Acesse: [http://localhost:8080](http://localhost:8080)

## Funcionalidades

- Listar todos os alunos cadastrados
- Filtrar alunos por status: **Todos / Ativos / Inativos**
- Contador de alunos (total, ativos e inativos)
- Cadastrar novo aluno com validação de campos
- Editar dados de um aluno existente
- Ver página de detalhes do aluno
- Ativar / Desativar aluno
- Excluir aluno com confirmação
- Validação de e-mail duplicado
- 4 alunos de exemplo pré-cadastrados (3 ativos, 1 inativo)

## Estrutura do Projeto

```
com.biopark.alunos/
├── AlunosAppApplication.java          # Classe principal
├── controller/
│   ├── AlunoController.java           # Controlador MVC de alunos
│   └── HomeController.java            # Redireciona / para /alunos
├── service/
│   └── AlunoService.java              # Regras de negócio
├── repository/
│   └── AlunoRepository.java           # Armazenamento em memória
└── model/
    └── Aluno.java                     # Entidade Aluno
```

## URLs Disponíveis

| URL                          | Método | Descrição                          |
|------------------------------|--------|------------------------------------|
| `/alunos`                    | GET    | Listar todos os alunos             |
| `/alunos?filtro=ativos`      | GET    | Listar apenas alunos ativos        |
| `/alunos?filtro=inativos`    | GET    | Listar apenas alunos inativos      |
| `/alunos/novo`               | GET    | Formulário de cadastro             |
| `/alunos/editar/{id}`        | GET    | Formulário de edição               |
| `/alunos/salvar`             | POST   | Salvar aluno (criar ou atualizar)  |
| `/alunos/detalhes/{id}`      | GET    | Página de detalhes do aluno        |
| `/alunos/status/{id}`        | GET    | Alternar status ativo/inativo      |
| `/alunos/excluir/{id}`       | POST   | Excluir aluno                      |

## Campos do Aluno

| Campo            | Tipo        | Validação                              |
|------------------|-------------|----------------------------------------|
| Nome             | String      | Obrigatório, entre 3 e 100 caracteres  |
| E-mail           | String      | Obrigatório, formato válido, único     |
| Curso            | String      | Obrigatório, entre 2 e 100 caracteres  |
| Data Nascimento  | LocalDate   | Obrigatória, deve ser no passado       |
| Status           | Boolean     | Ativo por padrão                       |
| Data Cadastro    | LocalDate   | Preenchida automaticamente             |
