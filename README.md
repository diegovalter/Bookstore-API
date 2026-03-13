# 👤 Automação de API - Bookstore (Rest-Assured & Java)

Este projeto realiza a automação completa do fluxo de usuário e gestão de livros utilizando a API **DemoQA Bookstore**. A solução cobre desde a criação de conta e autenticação até a manipulação de coleções de livros, garantindo a integridade dos fluxos principais da plataforma.

## 📋 Funcionalidades Automatizadas

### 🔐 Gestão de Conta e Segurança

* **Account Creation:** Criação de novos usuários via POST, validando o retorno do `userID`.
* **Token Generation:** Geração e extração dinâmica de tokens de acesso para autenticação Bearer.
* **User Authorization:** Validação do status de autorização do usuário no sistema.

### 📚 Operações de Livraria (Bookstore)

* **Catalog Query:** Consulta da lista de livros disponíveis e extração dinâmica de ISBNs.
* **Collection Management:** Adição de livros à coleção do usuário utilizando injeção de dados em tempo de execução.
* **User Profile Sync:** Validação dos livros associados ao perfil do usuário após a manipulação da coleção.

## 🛠️ Tecnologias Utilizadas

* **Java** — Linguagem base para o desenvolvimento dos testes.
* **Rest-Assured** — Framework para automação de testes de APIs REST.
* **JUnit 5** — Orquestração de testes com execução ordenada via `@Order`.
* **Hamcrest** — Biblioteca para asserções fluídas e legíveis.
* **Maven** — Gestão de dependências e automação de build.

## 🏗️ Estrutura do Projeto

```text
├── data/
│   ├── livro.json            # Template para adição de livros
│   └── user.json             # Payload de credenciais do usuário
├── src/
│   └── test/java/bookstore/
│       └── TestStore.java    # Scripts de teste (Account & Bookstore)
├── target/                   # Artefatos de compilação e reports
└── pom.xml                   # Configuração Maven e Dependências

```

## 🚀 Como Executar

**Limpar e Compilar:**

```bash
mvn clean compile

```

**Executar Testes:**

```bash
mvn test

```

*Os testes seguem uma ordem lógica rigorosa: Criar Usuário -> Gerar Token -> Autorizar -> Consultar Catálogo -> Adicionar Livro.*

## 💡 Diferenciais Técnicos

* **Execução Encadeada:** Utilização do `@TestMethodOrder` do JUnit 5 para garantir que os testes de negócio (como adicionar um livro) ocorram apenas após o sucesso da criação e autorização do usuário.
* **Manipulação de Payloads Dinâmicos:** Uso de uma função de apoio `lerjson()` combinada com `.replace()` para injetar o `userID` e o `isbn` capturados em tempo real nos arquivos JSON estáticos.
* **Persistência de Estado:** Uso de atributos estáticos para compartilhar o `token` e o `userID` entre diferentes métodos de teste, simulando um fluxo real de navegação do usuário.
* **Autenticação Centralizada:** Implementação de autenticação global via `io.restassured.RestAssured.authentication` para simplificar as requisições subsequentes ao login.