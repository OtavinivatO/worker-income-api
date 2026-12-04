# Worker Income API (Feito durante o curso JAVA do professor Nélio Alves)

API REST em **Spring Boot** que calcula a **renda mensal de um funcionário**: salário base somado ao valor dos contratos por hora firmados no mês consultado.

## Como funciona

Cada funcionário (`Worker`) pertence a um departamento (`Department`), tem um nível (`JUNIOR`, `MID_LEVEL` ou `SENIOR`), um salário base e uma lista de contratos por hora (`HourContract`).

A renda de um mês é calculada assim:

```
renda = salário base + Σ (valor por hora × horas) dos contratos daquele mês/ano
```

## Tecnologias

- Java 25
- Spring Boot 4.2 (Spring Web MVC + Spring Data JPA)
- Hibernate / JPA
- H2 Database (em memória)
- Maven

## Como rodar

Pré-requisito: JDK 25 instalado.

```bash
git clone https://github.com/SEU_USUARIO/worker-income-api.git
cd worker-income-api
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`.

A aplicação sobe em `http://localhost:8080`. Ao iniciar, a classe `SeedingConfig` popula o banco com dados de exemplo.

## Endpoint

### `GET /workers/{id}/income/{year}/{month}`

Retorna o nome, o departamento e a renda do funcionário no mês informado.

| Parâmetro | Tipo    | Descrição                    |
|-----------|---------|------------------------------|
| `id`      | Long    | ID do funcionário            |
| `year`    | Integer | Ano dos contratos (ex.: 2018) |
| `month`   | Integer | Mês dos contratos (1 a 12)   |

**Exemplo de requisição**

```
GET http://localhost:8080/workers/1/income/2018/8
```

**Exemplo de resposta**

```json
{
  "name": "Alex",
  "department": "Design",
  "income": 3000.0
}
```

O cálculo do exemplo, com os dados de seed: salário base de 1200,00 + contrato de 50,00 × 20h (1000,00) + contrato de 80,00 × 10h (800,00) = **3000,00**.

Para junho de 2018 (`/workers/1/income/2018/6`), a renda é 1200,00 + 30,00 × 18h = **1740,00**.

## Dados de exemplo (seed)

| Departamento | Funcionário | Nível     | Salário base |
|--------------|-------------|-----------|--------------|
| Design       | Alex        | MID_LEVEL | 1200,00      |

| Data       | Valor/hora | Horas |
|------------|------------|-------|
| 2018-08-20 | 50,00      | 20    |
| 2018-06-13 | 30,00      | 18    |
| 2018-08-25 | 80,00      | 10    |

## Console do H2

Com a aplicação rodando, acesse `http://localhost:8080/h2-console` para consultar as tabelas:

- **JDBC URL:** `jdbc:h2:mem:testdb`
- **User:** `sa`
- **Password:** (vazio)

O banco é em memória, então os dados são recriados a cada execução.

## Estrutura do projeto

```
src/main/java/com/devsuperior/Worker
├── WorkerApplication.java
├── config
│   └── SeedingConfig.java        # carga inicial de dados
├── controller
│   └── WorkerController.java     # endpoint REST
├── dto
│   └── WorkerIncomeDTO.java      # resposta da API (record)
├── entities
│   ├── Department.java
│   ├── HourContract.java
│   ├── Worker.java               # contém a regra income(year, month)
│   └── WorkerLevel.java
└── repositories
    ├── DepartmentRepository.java
    └── WorkerRepository.java
```

## Modelo de dados

- `Department` 1 — N `Worker`
- `Worker` 1 — N `HourContract` (com cascade e remoção de órfãos)

## Próximos passos

- [ ] Retornar 404 quando o funcionário não existir
- [ ] Validar o mês (1 a 12)
- [ ] Camada de serviço (`WorkerService`)
- [ ] Testes unitários e de integração
- [ ] Documentação com OpenAPI/Swagger
