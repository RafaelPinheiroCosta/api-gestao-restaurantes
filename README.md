
# API de Gestão de Restaurantes – Fases 1 e 2

Projeto desenvolvido como parte do **Tech Challenge** da PósTech FIAP, na disciplina de **Arquitetura e Desenvolvimento Java**.

A aplicação evolui em fases e, nesta versão, contempla os requisitos centrais das **Fases 1 e 2**:
- autenticação e gestão de usuários
- gestão de tipos de usuário
- gestão de restaurantes
- gestão de itens de cardápio
- tratamento padronizado de erros com **Problem Detail (RFC 7807)**
- documentação com **Swagger/OpenAPI**
- execução local e com **Docker Compose + MySQL**
- coleção Postman e testes automatizados

## Arquitetura

O projeto está organizado em camadas inspiradas em DDD/Clean Architecture:

- **rest**: endpoints HTTP e contratos de entrada/saída
- **controller**: orquestração da camada de apresentação
- **usecase**: regras de aplicação e casos de uso
- **entity / value object**: regras de domínio
- **gateway**: contratos de acesso externo
- **infrastructure**: persistência, segurança, mapeadores e integrações

## Funcionalidades implementadas

### Auth
- login com JWT
- obtenção do usuário autenticado

### Usuários
- cadastro
- busca por id
- listagem
- busca por nome
- atualização de dados
- alteração de senha em endpoint separado
- cadastro/atualização de endereço
- exclusão
- unicidade de email e login

### Tipos de usuário
- cadastro
- busca por id
- listagem
- atualização
- exclusão com bloqueio quando houver usuários associados

### Restaurantes
- cadastro
- busca por id
- listagem
- listagem por dono
- atualização
- exclusão

### Itens de cardápio
- cadastro
- busca por id
- listagem
- listagem por restaurante
- atualização
- exclusão

## Modelagem principal

### TipoUsuario
Representa os perfis cadastráveis do sistema. Nesta versão, o usuário possui **associação real** com `TipoUsuario` via chave estrangeira na tabela `usuarios`.

### Usuario
- `id` (UUID)
- `nome`
- `email`
- `login`
- `senhaHash`
- `statusCadastro`
- `tipoUsuario`
- `criadoEm`
- `atualizadoEm`
- `endereco`

### Restaurante
- `id`
- `nome`
- `endereco`
- `tipoCozinha`
- `horarioFuncionamento`
- `dono`

### ItemCardapio
- `id`
- `restaurante`
- `nome`
- `descricao`
- `preco`
- `apenasConsumoNoLocal`
- `caminhoFoto`

## Tecnologias
- Java 21
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- Bean Validation
- MySQL
- H2
- Swagger/OpenAPI
- JUnit 5
- Mockito
- REST-assured
- JaCoCo
- Docker / Docker Compose

## Perfis de execução

### Local (`local`)
Usa **H2 em memória** com inicialização por `schema.sql` e `data.sql`.

### Docker (`docker`)
Usa **MySQL** com scripts de inicialização em:
- `docker/mysql/init/01-schema.sql`
- `docker/mysql/init/02-data.sql`

## Como executar localmente

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

No Windows:

```bash
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

## Como executar com Docker

```bash
docker compose down -v
docker compose up --build
```

## Credenciais seed

### Dono
- login: `dono`
- senha: `Senha@123`

### Cliente
- login: `joao`
- senha: `Senha@123`

## Documentação
- Swagger UI: `/swagger-ui.html`
- OpenAPI JSON: `/v3/api-docs`

## Testes
- **unit**: testes unitários por caso de uso
- **integration**: testes de integração por recurso HTTP

Para rodar:

```bash
mvnw.cmd test
```

Cobertura:

```bash
mvnw.cmd verify
```

O relatório JaCoCo fica em `target/site/jacoco/index.html`.

## Entregáveis atendidos
- API funcional com endpoints das fases 1 e 2
- ProblemDetail (RFC 7807)
- Swagger com exemplos de sucesso e erro
- Docker Compose com banco relacional
- coleção Postman
- testes unitários e de integração
