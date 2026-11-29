# Baozi Store

API REST para gerenciamento de clientes, produtos e pedidos de uma loja de pão chinês. Projeto acadêmico da disciplina de Desenvolvimento Web Back-End da UNINTER.

Aluno: Fabricio Lami. RU: 5192232.

## Tecnologias

- Java 17 e Spring Boot 4.1.3.
- Spring Web MVC, Spring Data JPA e Jakarta Validation.
- H2 com persistência em arquivo e perfil de configuração para MySQL.
- Maven e Postman.

## Recursos

| Entidade | Atributos                            |
| -------- | ------------------------------------ |
| Cliente  | id, nome, clienteDesde               |
| Produto  | id, nome, preco, estoque             |
| Pedido   | id, clienteId, produtoId, quantidade |

Cada pedido está vinculado a um cliente e a um produto. Os identificadores são gerados pelo banco de dados. O atributo `estoque` indica a disponibilidade do produto.

## Endpoints

URL base: `http://localhost:8080`.

| Método | Clientes           | Produtos           | Pedidos           | Status de sucesso |
| ------- | ------------------ | ------------------ | ----------------- | ----------------- |
| POST    | /api/clientes      | /api/produtos      | /api/pedidos      | 201               |
| GET     | /api/clientes      | /api/produtos      | /api/pedidos      | 200               |
| GET     | /api/clientes/{id} | /api/produtos/{id} | /api/pedidos/{id} | 200               |
| PUT     | /api/clientes/{id} | /api/produtos/{id} | /api/pedidos/{id} | 200               |
| DELETE  | /api/clientes/{id} | /api/produtos/{id} | /api/pedidos/{id} | 204               |

[ ]

**Collections**

**Environments**### No items in this panel

**Documents**

**Specs**

**Mocks**

**Datasets**

**Toolsets**

**Flows**

**Environment**

[ ]

{{baseUrl}}/api/clientes/{{clienteId}}

* **Docs**
* **Params**
* **Authorization**
* **Headers**6
* **Body**
* **Scripts**
* **Settings**

**pm.**test**(**"HTTP 204"**, () **=>** pm.response.to.have.**status**(**204**));**

**204**No Content

**9 ms**

**104 B**

**AI**

#### New Chat

#### Start using Agent Mode!

**Your plan includes** **100 AI credits** **per month to use Agent Mode.**

**Baozi Store - Trabalho ADS**

**1**

Need help with the next steps?

* 
* 
* 
* 
* 
* 
* 
* 
* 
* 
* 
* 
* 
* 
* []()
* [](

Dados inválidos retornam HTTP 400; registros inexistentes retornam HTTP 404. Produtos indisponíveis e tentativas de exclusão de clientes ou produtos vinculados a pedidos retornam HTTP 409.

## Organização

- `model`: entidades, relacionamentos e validação dos atributos.
- `repository`: acesso e persistência dos dados.
- `controller`: operações HTTP e regras de integridade dos registros.
- `src/main/resources`: configurações da aplicação e do banco de dados.
- `postman`: coleção com as 15 requisições da API.
- `diagrama-caso-de-uso.png`: diagrama das operações do sistema.

Repositório: https://github.com/fabriciolami/baozi-store
