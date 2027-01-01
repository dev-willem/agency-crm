# Dependências

Versões conferidas em 31/12/2026; não fixar patch.

## Máquina (comum)

- Git
- Docker Desktop (PostgreSQL e Testcontainers)
- Um editor ou IDE

## Spring Boot (Java 25)

Ferramentas: JDK 25 e Maven via wrapper (`mvnw`, gerado pelo start.spring.io). Spring Boot 4.2.x.

| Dependência (artifactId) | Para que serve |
|---|---|
| `spring-boot-starter-webmvc` | API REST |
| `spring-boot-starter-data-jpa` | Acesso ao banco com JPA |
| `spring-boot-starter-security` | Autenticação e autorização |
| `spring-boot-starter-security-oauth2-resource-server` | Validação do JWT |
| `spring-boot-starter-validation` | Validação dos dados de entrada |
| `spring-boot-starter-flyway` | Migrações do banco |
| `flyway-database-postgresql` | Suporte do Flyway ao PostgreSQL |
| `postgresql` | Driver JDBC do PostgreSQL |
| `springdoc-openapi-starter-webmvc-ui` | Documentação OpenAPI e Swagger UI |

### Testes

| Dependência (artifactId) | Para que serve |
|---|---|
| `spring-boot-starter-data-jpa-test` | Testes da camada JPA |
| `spring-boot-starter-flyway-test` | Testes com as migrações |
| `spring-boot-starter-security-test` | Testes de segurança |
| `spring-boot-starter-security-oauth2-resource-server-test` | Testes com JWT |
| `spring-boot-starter-validation-test` | Testes de validação |
| `spring-boot-starter-webmvc-test` | Testes dos endpoints |
| `spring-boot-testcontainers` | Integração do Spring Boot com Testcontainers |
| `testcontainers-junit-jupiter` | Testcontainers no JUnit |
| `testcontainers-postgresql` | PostgreSQL descartável para testes |

Projeto pronto no Initializr:

<https://start.spring.io/#!bootVersion=4.2.1&javaVersion=25&type=maven-project&dependencies=web,data-jpa,security,oauth2-resource-server,validation,flyway,postgresql,springdoc-openapi,testcontainers>

## NestJS (Node 24)

Ferramentas:

- Node 24 (24.11 ou mais novo, exigido pelo Prisma)
- pnpm
- `@nestjs/cli` 12: `npx @nestjs/cli@12 new crm-api`
- TypeScript 6 (o Nest CLI depende de `~6.0`; não atualizar para a 7)

### Execução

| Dependência | Para que serve |
|---|---|
| `@nestjs/core` (12) | Núcleo do NestJS |
| `@nestjs/common` (12) | Decorators e utilitários |
| `@nestjs/platform-express` (12) | Servidor HTTP com Express |
| `reflect-metadata` | Metadados usados pelos decorators |
| `rxjs` | Programação reativa, exigida pelo NestJS |
| `@nestjs/config` | Variáveis de ambiente |
| `@nestjs/jwt` | Emissão e validação do JWT |
| `@nestjs/swagger` | Documentação OpenAPI |
| `class-validator` | Validação dos dados de entrada |
| `class-transformer` | Conversão da entrada em objetos |
| `argon2` | Hash de senha |
| `@prisma/client` (7) | Cliente do banco |
| `@prisma/adapter-pg` (7) | Conexão do Prisma com o PostgreSQL |

### Desenvolvimento

| Dependência | Para que serve |
|---|---|
| `prisma` (7) | CLI e migrações |
| `typescript` (~6.0) | Compilador |
| `@nestjs/testing` | Utilitários de teste do NestJS |
| `vitest` | Execução dos testes |
| `supertest` | Testes dos endpoints |

> **Atenção:** em 31/12/2026, `npm install prisma` sem versão traz a 8.x, enquanto `@prisma/client` está em 7.x. Fixe os dois em 7.

### Instalação

```bash
pnpm add @nestjs/core@12 @nestjs/common@12 @nestjs/platform-express@12 reflect-metadata rxjs @nestjs/config @nestjs/jwt @nestjs/swagger class-validator class-transformer argon2 @prisma/client@7 @prisma/adapter-pg@7
```

```bash
pnpm add -D prisma@7 typescript@~6.0 @nestjs/testing vitest supertest
```
