# GameShelf API

API REST foi desenvolvida com Spring Boot para gerenciamento de uma biblioteca pessoal de jogos.

O projeto permite cadastrar, consultar, atualizar e excluir jogos, utilizando PostgreSQL para persistência dos dados.

## Tecnologias utilizadas no Projeto

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven
- JUnit 5
- Mockito
- Docker e Docker Compose
- Spring Boot Actuator

## Estrutura do projeto

O projeto utiliza  separação de responsabilidades em três camadas principais:

- **Controller:** recebe e responde às requisições HTTP
- **Service:** concentra as regras de negócio
- **Repository:** realiza a comunicação com o banco de dados.

## Entidade Jogo

A entidade principal possui os seguintes atributos:

| Atributo | Tipo |
|---|---|
| id | Long |
| titulo | String |
| plataforma | String |
| genero | String |
| anoLancamento | Integer |
| zerado | Boolean |

## Configuração do banco de dados

O projeto utiliza o PostgreSQL.

Crie um banco de dados chamado `gameshelf` e configure as variáveis de ambiente antes de executar a aplicação.

No PowerShell:

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "sua_senha"
```

Substitua `sua_senha` pela senha do seu PostgreSQL.

A aplicação utiliza essas variáveis para obter as credenciais de conexão, evitando deixar a senha diretamente no código-fonte.

## Como executar o projeto localmente

**1. Pré-requisitos**

- Java 21 instalado.
- PostgreSQL instalado e em execução.
- Banco de dados `gameshelf` criado.

**2. Executar a aplicação**

Na pasta raiz do projeto, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

A API ficará disponível em:

`http://localhost:8080`

## Executar os testes

Para executar os testes automatizados:

```powershell
.\mvnw.cmd test
```

Os testes do Service utilizam JUnit e Mockito, verificando cenários de sucesso e de erro.

## Gerar o JAR

Para gerar o pacote executável:

```powershell
.\mvnw.cmd clean package
```

O arquivo JAR será gerado no diretório `target`.

Para executar:

```powershell
java -jar target/gameshelf-0.0.1-SNAPSHOT.jar
```

As variáveis `DB_USERNAME` e `DB_PASSWORD` também devem estar configuradas no ambiente em que o JAR será executado.

## Executar com Docker Compose

O projeto possui um `Dockerfile` para a API e um arquivo `compose.yaml` que integra a aplicação ao PostgreSQL.

Configure a senha no PowerShell:

```powershell
$env:DB_PASSWORD = "sua_senha"
```

Em seguida, execute:

```powershell
docker compose up --build
```

O Compose inicia os serviços da API e do PostgreSQL, além de configurar um volume para persistência dos dados do banco.

Para encerrar os containers:

```powershell
docker compose down
```

## Endpoints da API

| Método HTTP | Endpoint | Operação |
|---|---|---|
| POST | `/api/jogos` | Cadastrar jogo |
| GET | `/api/jogos` | Listar jogos |
| GET | `/api/jogos/{id}` | Buscar jogo por ID |
| PUT | `/api/jogos/{id}` | Atualizar jogo |
| DELETE | `/api/jogos/{id}` | Excluir jogo |

## Spring Boot Actuator

O projeto utiliza Spring Boot Actuator para disponibilizar informações sobre a saúde da aplicação.

Endpoint:

`http://localhost:8080/actuator/health`

Uma resposta com status `UP` indica que a verificação de saúde está positiva.

## Testes e validações realizadas

Durante o desenvolvimento, foram realizados:

- Testes unitários do Service com JUnit e Mockito.
- Geração do JAR com Maven.
- Execução da aplicação fora da IDE.
- Verificação da conexão com PostgreSQL.
- Verificação do endpoint `/actuator/health`.
- Execução dos serviços utilizando Docker Compose.

## Objetivo acadêmico

Este projeto foi desenvolvido como atividade individual da disciplina de Back-End Frameworks, com o objetivo de aplicar conceitos de testes automatizados, persistência de dados, geração de aplicações executáveis, configuração por variáveis de ambiente, conteinerização e monitoramento com Spring Boot Actuator.