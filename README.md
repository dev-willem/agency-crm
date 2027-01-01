# agency-crm

Projeto para exercitar Java + Sprint Boot & Typescript + Nest
CRM simples para uma agência (referências: Pipedrive, Twenty), feito para treinar o mesmo back-end em Spring Boot e em NestJS: mesma API REST e mesmo modelo no PostgreSQL. Projeto de estudo, em fase inicial: os dois lados ainda são o scaffold.

## Estrutura

| Pasta | Conteúdo |
|---|---|
| `JAVA/agencycrm/` | Back-end Spring Boot 4.2 (Maven Wrapper) |
| `TS/agencycrm/` | Back-end NestJS 12 (ESM, pnpm, Vitest, Prisma 7) |
| `docs/` | Requisitos, dependências e design |

## Requisitos

- Git
- Docker Desktop (PostgreSQL e Testcontainers)
- Java: JDK 25 (o `pom.xml` hoje compila para Java 17)
- NestJS: Node 24.11 ou mais novo e pnpm

## NestJS

Os comandos `pnpm` precisam ser executados dentro de `TS/agencycrm/`.

```bash
cd TS/agencycrm
pnpm install
pnpm start:dev   # porta 3000, ou a variável PORT
pnpm test
pnpm test:e2e
pnpm lint
pnpm build
```

## Spring Boot

Com o Docker em execução (o banco sobe via Testcontainers). No PowerShell ou cmd, use `.\mvnw.cmd` no lugar de `./mvnw`.

```bash
cd JAVA/agencycrm
./mvnw spring-boot:test-run   # sobe a aplicação com um PostgreSQL descartável
./mvnw test
```

## Documentação

- [Requisitos](docs/requisitos.md): entidades, perfis, API e critérios de aceite
- [Dependências](docs/dependencias.md): versões e bibliotecas de cada lado
- [Design](docs/design/): telas (`crm-agencia.figcraft` e PNGs)

## Front-end (Vue 3 + TypeScript)

Projeto base em `FRONT/agencycrm/`, ainda sem telas.

```bash
cd FRONT/agencycrm
pnpm install
pnpm dev
```
