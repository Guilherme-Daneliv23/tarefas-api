# Desenvolvimento de uma API REST para um Gerenciador de Tarefas - Desenvolvimento Web

![Logo Universidade Estadual de Ponta Grossa](https://github.com/user-attachments/assets/093a1753-5555-4ef6-92a4-0d6ace536b42)

## 🧑‍💻Alunos

* Guilherme Daneliv
* Alice Manuela da Silva de Azambuja
* Mateus Augusto de Oliveira Assis

## 🎯Objetivo
O objetivo é desenvolver, do zero, uma aplicação completa para o gerenciamento de tarefas — uma To-Do List — reforçando conceitos de Spring Boot, Spring Data JPA, mapeamento objeto-relacional (ORM) com Hibernate e a criação de endpoints REST funcionais.

## 💻 Contexto
Neste projeto, o aluno assume o papel de desenvolvedor backend responsável por criar a API principal de um novo aplicativo de produtividade.
Essa API será o núcleo do sistema, permitindo criar, consultar, atualizar e excluir tarefas, e servirá de base para versões futuras do aplicativo em plataformas web e mobile.

## 🚀 Tecnologias Utilizadas
* ☕ **Java 17** → Linguagem principal utilizada no desenvolvimento da aplicação.

* 🌱 **Spring Boot 3.5** → Framework que simplifica a criação de APIs REST, oferecendo um ambiente leve e produtivo para aplicações Java.

* 🧩 **Spring Data JPA** → Abstrai o acesso ao banco de dados, permitindo operações CRUD de forma simples com o poder do Hibernate.

* 🐘 **PostgreSQL** → Banco de dados relacional utilizado para armazenar e gerenciar as informações das tarefas.

* ⚙️ **Maven** → Gerenciador de dependências e automação de build, responsável pela configuração e empacotamento do projeto.

* 🧪 **Talend API Tester** → Ferramenta usada para realizar testes das rotas HTTP da API, validando o comportamento e as respostas dos endpoints.

* 🔍 **Jakarta Validation** (Spring Boot Starter Validation) → Biblioteca utilizada para validar os dados de entrada (como descrição obrigatória e prioridade entre 1 e 5).

## 📡 Rotas da API
| 🧭 **Método** | 🌐 **Endpoint**  | 📝 **Descrição**                                                | ⚙️ **Códigos HTTP**                                                                     |
| :-----------: | :--------------- | :-------------------------------------------------------------- | :-------------------------------------------------------------------------------------- |
|    **POST**   | `/`              | Cria uma nova tarefa com validação de dados (`@Valid`).         | `201 CREATED`, `400 BAD REQUEST` *(validação)*, `500 INTERNAL SERVER ERROR`             |
|    **GET**    | `/`              | Lista todas as tarefas ou filtra por descrição (`?descricao=`). | `200 OK`, `204 NO CONTENT`, `500 INTERNAL SERVER ERROR`                                 |
|    **GET**    | `/{id}`          | Retorna uma tarefa específica pelo ID.                          | `200 OK`, `404 NOT FOUND`, `500 INTERNAL SERVER ERROR`                                  |
|    **PUT**    | `/{id}`          | Atualiza os dados de uma tarefa existente.                      | `200 OK`, `400 BAD REQUEST` *(validação)*, `404 NOT FOUND`, `500 INTERNAL SERVER ERROR` |
|   **DELETE**  | `/{id}`          | Remove uma tarefa pelo ID.                                      | `204 NO CONTENT`, `500 INTERNAL SERVER ERROR`                                           |
|    **GET**    | `/pendentes`     | Lista todas as tarefas ainda não concluídas.                    | `200 OK`, `204 NO CONTENT`, `500 INTERNAL SERVER ERROR`                                 |
|   **PATCH**   | `/{id}/concluir` | Marca uma tarefa como concluída.                                | `200 OK`, `404 NOT FOUND`, `500 INTERNAL SERVER ERROR`                                  |

## 🟣 Estrutura de pastas
```
TAREFAS-API
├── .mvn/                      # Configurações do Maven Wrapper
├── .vscode/                   # Configurações do VS Code
├── src/
│   ├── main/
│   │   ├── java/dw/tarefas_api/
│   │   │   ├── control/        # Controladores REST (endpoints da API)
│   │   │   ├── exception/      # (Reservado para tratamento de exceções)
│   │   │   ├── model/          # Classes de modelo (entidades JPA)
│   │   │   ├── repository/     # Interfaces JPA Repository
│   │   │   └── TarefasApiApplication.java  # Classe principal (entry point)
│   │   └── resources/
│   │       ├── static/         # Arquivos estáticos (HTML, CSS, JS)
│   │       ├── templates/      # Templates HTML (caso necessário)
│   │       └── application.properties  # Configurações do Spring Boot
│   └── test/                   # Testes automatizados (JUnit)
├── target/                     # Saída da build (gerado automaticamente)
├── .gitignore                  # Arquivos e pastas ignorados pelo Git
├── .gitattributes              # Configuração de atributos do Git
├── LICENSE                     # Licença do projeto (MIT)
├── HELP.md                     # Documentação gerada pelo Spring Initializr
├── mvnw / mvnw.cmd             # Maven Wrapper (executável cross-platform)
└── pom.xml                     # Arquivo principal de dependências e build
```

## 📝Passo a passo da criação do projeto
* Criação da estrutura base no Springboot Initializr
* Inicialização do projeto no VS Code
* Criação do Banco no PostgreSQL
* Configuração do arquivo applications.proprieties
* Criação do pacote repository e do arquivo TarefaRepository.java para configurar a interação com o banco usando o JPA
* Criação do pacote model para definir a classe Tarefa.java bem como o mapeamento dela para uma entidade de banco usando as anotações JPA
* Criação do pacote control para definir o controlador da aplicação (TarefaController.java) com todas as rotas solicitadas no trabalho
* Testes iniciais com o Talend API Tester
* Criação do pacote exception para definir o tratamento de erros personalizado (verificação - pontuação extra)
* Alterações no pom.xml para adicionar a dependência do Spring Boot Starter Validation
* Alterações no model e no controller da aplicação para fazer as validações
* Testes finais no Talend API Tester
