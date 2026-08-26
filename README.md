# API de SMS

API desenvolvida com **Java e Spring Boot** para envio e consulta de SMS.

## Tecnologias

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Lombok
- MapStruct
- Gradle
- GlobalExeptionalHandler
- Exceptions

## Endpoints

### Enviar SMS

**POST** `/sms`

Exemplo de requisição:

    {
      "phoneNumber": "11112222"
    }

O SMS recebe o status `ENVIADO` quando possui um número de telefone. Caso o número não seja informado, recebe o status `ERRO_DE_ENVIO`.

### Buscar SMS

**GET** `/sms`

Retorna os SMS enviados nas **últimas 24 horas**.

Durante a consulta, os SMS com status `ENVIADO` são atualizados para `RECEBIDO`.

## Exemplo de resposta

    {
      "id": 1,
      "phoneNumber": "11112222",
      "status": "RECEBIDO",
      "sentAt": "26-08-2026 13:00:00"
    }


## Tratamento de exceções

A aplicação possui um **GlobalExceptionHandler** para centralizar o tratamento das exceções e retornar respostas HTTP adequadas para cada situação.

## Executando o projeto

Configure o banco de dados no `application.properties` 
