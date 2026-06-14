# 🚀 Como Executar o Projeto

# 🔄 Executar Pipeline Manualmente via CICD (GitHub Actions)

O projeto possui pipeline automatizada utilizando GitHub Actions.

Acesse:

```text
GitHub → Actions → integration-tests → Run workflow
```

Selecione a branch desejada e clique em:

```text
Run workflow
```

---

## Pré-requisitos

Certifique-se de possuir as seguintes ferramentas instaladas:

- Java 21
- Gradle 8+
- Git

### Verificar versões

```bash
java --version
```

```bash
gradle --version
```

```bash
git --version
```

---

## Clonar o Repositório

```bash
git clone https://github.com/CaiquePrado/restful-booker-api-test.git
```

Acesse a pasta do projeto:

```bash
cd restful-booker-api-test
```

---

## Executar os Testes Localmente

### Executar todos os testes

Linux / MacOS

```bash
./gradlew clean test
```

Windows

```bash
gradlew.bat clean test
```

---

### Executar uma classe específica

```bash
./gradlew test --tests BookerHealthCheckTest
```

ou

```bash
gradlew.bat test --tests BookerHealthCheckTest
```

---

### Executar um método específico

```bash
./gradlew test --tests "BookerHealthCheckTest.shouldValidateHealthCheck"
```

---

### Executar utilizando um ambiente específico

Exemplo:

```bash
./gradlew clean test -Penv=dev
```

```bash
./gradlew clean test -Penv=hml
```

```bash
./gradlew clean test -Penv=prod
```

# 🐞 Bug Report - Restful Booker API

# BUG-001 - Campo `firstname` aceita valor Boolean

**Endpoint**

```http
POST /booking
```

**Severidade:** Major  
**Prioridade:** High

## Passos para Reprodução

Enviar a seguinte requisição:

```json
{
  "firstname": false,
  "lastname": "Prado",
  "totalprice": 100,
  "depositpaid": true,
  "bookingdates": {
    "checkin": "2025-01-01",
    "checkout": "2025-01-10"
  }
}
```

## Resultado Atual

```http
200 OK
```

Booking criada com sucesso.

## Resultado Esperado

```http
400 Bad Request
```

Campo deve aceitar apenas valores do tipo String.

## Impacto

Permite persistência de dados inválidos.

---

# BUG-002 - Campo `lastname` aceita valor Boolean

**Endpoint**

```http
POST /booking
```

**Categoria:** Validação de Dados

## Resultado Atual

```json
{
  "lastname": false
}
```

```http
200 OK
```

## Resultado Esperado

```http
400 Bad Request
```

Campo deve aceitar apenas valores do tipo String.

---

# BUG-003 - Campo `totalprice` perde casas decimais

**Endpoint**

```http
POST /booking
```

**Categoria:** Integridade de Dados

**Severidade:** Major

## Entrada

```json
{
  "totalprice": 100.58
}
```

## Resultado Atual

```json
{
  "totalprice": 100
}
```

## Resultado Esperado

```json
{
  "totalprice": 100.58
}
```

## Impacto

Perda de precisão em valores financeiros.

---

# BUG-004 - Campo `totalprice` aceita String

**Endpoint**

```http
POST /booking
```

**Categoria:** Validação de Tipos

## Entrada

```json
{
  "totalprice": "Text"
}
```

## Resultado Atual

```json
{
  "totalprice": null
}
```

```http
200 OK
```

## Resultado Esperado

```http
400 Bad Request
```

```json
{
  "error": "Invalid data type. Expected Number."
}
```

---

# BUG-005 - Campo `depositpaid` aceita Number

**Endpoint**

```http
POST /booking
```

**Categoria:** Validação de Tipos

## Entrada

```json
{
  "depositpaid": 1000
}
```

## Resultado Atual

```json
{
  "depositpaid": true
}
```

```http
200 OK
```

## Resultado Esperado

```http
400 Bad Request
```

Campo deve aceitar apenas:

```json
true
```

ou

```json
false
```

---

# BUG-006 - Checkout anterior ao Check-in

**Endpoint**

```http
POST /booking
```

**Categoria:** Regra de Negócio

## Entrada

```json
{
  "bookingdates": {
    "checkin": "2025-12-20",
    "checkout": "2025-12-10"
  }
}
```

## Resultado Atual

```http
200 OK
```

Booking criada com sucesso.

## Resultado Esperado

```http
400 Bad Request
```

Mensagem indicando que a data de checkout não pode ser anterior à data de check-in.

---

# BUG-007 - Datas inválidas geram valores NaN

**Endpoint**

```http
POST /booking
```

**Categoria:** Tratamento de Erros

**Severidade:** Critical

## Entrada

```json
{
  "bookingdates": {
    "checkin": "abc",
    "checkout": "xyz"
  }
}
```

## Resultado Atual

```json
{
  "bookingdates": {
    "checkin": "0NaN-aN-aN",
    "checkout": "0NaN-aN-aN"
  }
}
```

```http
200 OK
```

## Resultado Esperado

```http
400 Bad Request
```

```json
{
  "error": "Invalid date format"
}
```

## Impacto

Ausência de validação adequada de datas.

---

# BUG-008 - Campos de data aceitam Number

**Endpoint**

```http
POST /booking
```

**Categoria:** Validação de Tipos

## Entrada

```json
{
  "bookingdates": {
    "checkin": 123,
    "checkout": 456
  }
}
```

## Resultado Atual

```json
{
  "bookingdates": {
    "checkin": "1970-01-01",
    "checkout": "1970-01-01"
  }
}
```

```http
200 OK
```

## Resultado Esperado

```http
400 Bad Request
```

Campos devem aceitar apenas datas no formato:

```text
YYYY-MM-DD
```

---

# BUG-009 - Campo `totalprice` aceita valores negativos

**Endpoint**

```http
POST /booking
```

**Categoria:** Regra de Negócio

## Entrada

```json
{
  "totalprice": -1000
}
```

## Resultado Atual

```http
200 OK
```

Booking criada com sucesso.

## Resultado Esperado

```http
400 Bad Request
```

O valor deve ser maior ou igual a zero.

---

# BUG-010 - Campo `firstname` inválido retorna erro 500

**Endpoint**

```http
POST /booking
```

**Categoria:** Tratamento de Erros

**Severidade:** Critical

## Entrada

```json
{
  "firstname": 122
}
```

## Resultado Atual

```http
500 Internal Server Error
```

## Resultado Esperado

```http
400 Bad Request
```

## Impacto

Erro de validação do cliente está sendo tratado como erro interno da aplicação.

---

# Observações

### Atualização de recurso removido

Após excluir um booking, uma tentativa de atualização retorna:

```http
405 Method Not Allowed
```

Embora um retorno `404 Not Found` pudesse ser mais intuitivo, a documentação da API não especifica claramente o comportamento esperado para esse cenário.

Portanto, recomenda-se registrar como **possível melhoria de contrato**, e não necessariamente como defeito.
