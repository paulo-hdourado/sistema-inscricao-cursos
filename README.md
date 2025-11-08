# 🎓 Sistema de Gerenciamento de Cursos (Java)

Aplicação de console em Java para gerenciamento de alunos, cursos e inscrições, construída com foco em arquitetura em camadas e boas práticas de Orientação a Objetos.

Este projeto simula o back-end de um sistema de matrícula, onde a lógica de negócio é separada da camada de dados e da interface do usuário.

## 🏛️ Arquitetura e Design

O projeto é estruturado em uma **arquitetura de 3 camadas** para garantir a Separação de Preocupações (SoC) e o baixo acoplamento:

* **`model` (Camada de Domínio):** Contém as entidades puras (POJOs) que representam os dados do sistema (`Aluno`, `Curso`, `Inscricao`).
* **`repository` (Camada de Persistência):** Define as **interfaces** para acesso aos dados (`AlunoRepository`). As implementações (`AlunoRepositoryImpl`) simulam um banco de dados em memória usando `ArrayList`.
* **`service` (Camada de Negócio):** Contém a **lógica de negócio** e as regras do sistema (ex: validar vagas, checar duplicatas). Esta camada coordena os repositórios para executar as operações.

A inicialização no `Main` utiliza **Injeção de Dependência (DI)** manual para fornecer as implementações dos repositórios ao serviço. Isso torna o sistema flexível e fácil de testar, seguindo os princípios **SOLID**.

## ✨ Funcionalidades (Features)

* **Gerenciamento de Alunos:**
    * Cadastrar novos alunos (com geração de matrícula sequencial).
    * Listar todos os alunos cadastrados.
* **Gerenciamento de Cursos:**
    * Cadastrar novos cursos (com validação de código duplicado).
    * Listar todos os cursos e suas vagas disponíveis.
* **Gerenciamento de Inscrições:**
    * Realizar inscrição de um aluno em um curso.
    * **Validação de Regra de Negócio:** O sistema impede a inscrição se o curso não tiver vagas ou se o aluno já estiver inscrito.
    * Cancelar uma inscrição existente.
    * **Lógica de Transação:** Ao cancelar, a vaga é devolvida ao total de vagas do curso.
    * Listar todas as inscrições de um aluno específico.

## 🚀 Tecnologias e Conceitos Aplicados

* **Java (JDK 21)**
* **Programação Orientada a Objetos (OOP)**
* **Padrão de Camadas (3-Layer Architecture)**
* **Injeção de Dependência (DI)**
* **Programação voltada a Interfaces** (Princípio de Inversão de Dependência - SOLID)
* **Collections Framework** (`List`, `ArrayList`)
* **Encapsulamento** (com cópias defensivas nos repositórios)