👥 Autores

Pedro Henrique Bergara

Henrique Izzi

💡 Ideia do Projeto

O SmartManagement é um sistema criado para facilitar a organização de tarefas, reuniões e atividades dentro de uma rotina pessoal ou profissional.

Este repositório contém a API responsável pelo gerenciamento das Meetings, permitindo operações completas de CRUD.
O objetivo é centralizar a administração de compromissos e melhorar o fluxo de organização com endpoints bem estruturados e documentados.

Tecnologias Utilizadas

Java 21

Gradle

Spring Boot

Swagger / Springdoc OpenAPI

Como rodar o projeto
1.Clone o repositorio 
  git clone https://github.com/PedroHBergara/SmartManagement.git
cd SmartManagement

2.Execute o projeto

3.A API ficara disponivel em 
http://localhost:8080


| Método   | Endpoint         | Descrição                  |
| -------- | ---------------- | -------------------------- |
| `POST`   | `/meetings`      | Cria uma meeting           |
| `GET`    | `/meetings`      | Lista todas as meetings    |
| `GET`    | `/meetings/{id}` | Busca meeting por ID       |
| `PUT`    | `/meetings/{id}` | Atualiza meeting existente |
| `DELETE` | `/meetings/{id}` | Remove meeting             |

realizando um post o corpo da requisição deve estar assim

{
  "organizerId": 0,
  "title": "test",
  "description": "string",
  "startTime": "2025-11-22T14:24:32.068Z",
  "endTime": "2025-11-22T14:24:32.068Z",
  "inviteeEmails": "test",
  "googleEventId": "test"
}


