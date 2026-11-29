# Baozi Store - API REST

Trabalho da disciplina de Desenvolvimento Web Back-End.

API REST de uma loja de baozi, com cadastro de clientes, produtos e pedidos, feita com Spring Boot e banco H2.

## Tecnologias

- Java 21
- Spring Boot 4
- Spring Data JPA
- H2 (banco em arquivo)
- Maven

## Como executar

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou Mac:

```bash
./mvnw spring-boot:run
```

Depois disso a API fica disponível em http://localhost:8080.

O console do H2 pode ser aberto em http://localhost:8080/h2-console usando:

- JDBC URL: `jdbc:h2:file:./baozistore`
- Usuário: `sa`
- Senha: (em branco)

## Endpoints

### Clientes (`/clientes`)

| Método | Rota            | Descrição                  |
| ------ | --------------- | -------------------------- |
| POST   | `/clientes`     | Cadastra um cliente        |
| GET    | `/clientes`     | Lista todos os clientes    |
| GET    | `/clientes/{id}`| Busca um cliente pelo id   |
| DELETE | `/clientes/{id}`| Remove um cliente          |

### Produtos (`/produtos`)

| Método | Rota            | Descrição                  |
| ------ | --------------- | -------------------------- |
| POST   | `/produtos`     | Cadastra um produto        |
| GET    | `/produtos`     | Lista todos os produtos    |
| GET    | `/produtos/{id}`| Busca um produto pelo id   |
| DELETE | `/produtos/{id}`| Remove um produto          |

### Pedidos (`/pedidos`)

| Método | Rota            | Descrição                  |
| ------ | --------------- | -------------------------- |
| POST   | `/pedidos`      | Registra um pedido         |
| GET    | `/pedidos`      | Lista todos os pedidos     |
| GET    | `/pedidos/{id}` | Busca um pedido pelo id    |
| DELETE | `/pedidos/{id}` | Remove um pedido           |

## Exemplos de requisição

Criar um cliente:

```json
{
  "nome": "João da Silva",
  "clienteDesde": "2026-11-20"
}
```

Criar um produto:

```json
{
  "nome": "Baozi de frango",
  "preco": 9.50,
  "estoque": true
}
```

Criar um pedido:

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 4
}
```

## Observações

- O banco é salvo no arquivo `baozistore.mv.db`, então os dados continuam lá depois de parar a aplicação.
- As requisições foram testadas no Postman.
