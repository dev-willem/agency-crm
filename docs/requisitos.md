# CRM de agência: requisitos

## Objetivo

CRM simples para uma agência (referências: Pipedrive, Twenty), para treinar o mesmo back-end em Spring Boot e em NestJS.

## Fora de escopo

E-mail, relatórios, automações, multi-agência e código do front-end.

## Entidades

| Entidade | Campos |
|---|---|
| Usuário | nome, e-mail (único), senha (com hash), perfil, ativo |
| Contato | nome, empresa, e-mail, telefone |
| Negócio | título, contato, valor, etapa, responsável |
| Proposta | negócio, valor, descrição, status (Rascunho, Enviada, Aceita, Recusada) |
| Tarefa | negócio, título, vencimento, concluída |

Propostas e tarefas pertencem a um negócio e herdam a regra de acesso dele.

## Funil

Lead → Qualificado → Proposta → Negociação → Ganho / Perdido

Um negócio pode ser movido para qualquer coluna.

## Perfis

| Perfil | Acesso |
|---|---|
| Admin | Tudo, inclusive usuários e perfis |
| Gestor | Vê e edita todos os negócios, contatos, propostas e tarefas; não gerencia usuários |
| Vendedor | Vê, cria e edita contatos; vê, cria e edita só os próprios negócios, propostas e tarefas |

Quando o Vendedor cria um negócio, ele é o responsável. Gestor e Admin podem atribuir qualquer responsável.

## Telas

- Funil (kanban)
- Detalhe do negócio (propostas e tarefas)
- Contatos
- Usuários e perfis

## API REST

A mesma para os dois back-ends, com o mesmo modelo no PostgreSQL.

- Login, que retorna um JWT
- CRUD em `/usuarios` (somente Admin)
- CRUD em `/contatos`
- CRUD em `/negocios`, incluindo `PATCH` da etapa
- CRUD em `/negocios/{id}/propostas`
- CRUD em `/negocios/{id}/tarefas`

## Critérios de aceite

### Login

- Dado um usuário ativo, quando fizer login com e-mail e senha corretos, então recebe um JWT.
- Dado um usuário inativo, quando tentar fazer login, então o login é recusado.
- Dada uma requisição sem token, quando acessar a API (exceto o login), então recebe 401.

### Funil

- Dado um negócio em qualquer etapa, quando for movido para outra coluna, então a nova etapa é salva.
- Dado um Vendedor, quando pedir o negócio de outro, então recebe 404.
- Dado um Vendedor, quando criar um negócio, então ele é o responsável.

### Contatos

- Dado um Vendedor, quando criar um contato, então o contato aparece na lista.

### Propostas

- Dado um negócio próprio, quando o Vendedor criar uma proposta, então ela aparece no detalhe do negócio.
- Dado um negócio de outro, quando o Vendedor pedir as propostas dele, então recebe 404.

### Tarefas

- Dada uma tarefa de um negócio próprio, quando o Vendedor marcá-la como concluída, então a mudança é salva.
- Dado um negócio de outro, quando o Vendedor pedir as tarefas dele, então recebe 404.

### Usuários

- Dado um Admin, quando criar um usuário, então a senha é salva com hash.
- Dado um Gestor, quando acessar `/usuarios`, então recebe 403.
