# E-commerce Admin

Área administrativa de um e-commerce, desenvolvida como projeto final da disciplina PW45S (UTFPR).
Permite processar os pedidos realizados pelos clientes: acompanhar pelo dashboard, alterar a situação,
anexar documentos (nota fiscal, comprovantes) e notificar o cliente por e-mail a cada alteração.

## Tecnologias

- **Back-end:** Java 25, Spring Boot 4, Spring Security (JWT), Spring Data JPA, Flyway, Spring Mail, OpenAPI (Swagger)
- **Front-end:** React, TypeScript, Vite, PrimeReact, Chart.js
- **Serviços de apoio (Docker):** PostgreSQL, RustFS (armazenamento compatível com S3) e Mailpit (servidor SMTP de testes)

## Como executar

### 1. Serviços de apoio

Na raiz do projeto:

```bash
docker compose up -d
```

| Serviço | Endereço | Acesso |
|---|---|---|
| PostgreSQL | localhost:5432 | banco `ecommerce`, usuário `postgres`, senha `postgres` |
| RustFS (console) | http://localhost:9001 | `rustfsadmin` / `rustfsadmin` |
| Mailpit (caixa de e-mails) | http://localhost:8025 | - |

### 2. Back-end

```bash
cd server
./mvnw spring-boot:run
```

A API sobe em http://localhost:8080. As tabelas e os dados de exemplo são criados automaticamente pelo Flyway.

Documentação da API (Swagger): http://localhost:8080/swagger-ui/index.html

### 3. Front-end

```bash
cd client
npm install
npm run dev
```

Acesse http://localhost:5173.

## Usuários de exemplo

Todos com a senha `123`.

| Usuário | Perfil | Situação |
|---|---|---|
| admin | ADMIN | ativo |
| other | OPERADOR | ativo |
| teste | VISUALIZADOR | ativo |
| novo | sem perfil | inativo (aguardando ativação) |

## Perfis

| Perfil | Permissões |
|---|---|
| ADMIN | Acesso total: gerencia usuários, pedidos e anexos |
| OPERADOR | Dashboard, pedidos, alteração de situação e anexos |
| VISUALIZADOR | Apenas leitura: dashboard, pedidos e anexos |

Novos usuários se cadastram pela tela de cadastro e ficam inativos até um ADMIN atribuir um perfil e ativar a conta.
Ao ser ativado, o usuário recebe um e-mail avisando que já pode acessar o sistema.

## Ciclo de vida do pedido

```
AGUARDANDO_PAGAMENTO -> PAGO | CANCELADO
PAGO                 -> EM_SEPARACAO | CANCELADO
EM_SEPARACAO         -> EM_TRANSPORTE (exige nota fiscal em PDF anexada)
EM_TRANSPORTE        -> ENTREGUE
```

`ENTREGUE` e `CANCELADO` são estados finais. Transições inválidas retornam erro 400.
A cada alteração é registrado o histórico (usuário, data, situação anterior e nova) e o cliente recebe um e-mail.
Ao enviar para transporte, a nota fiscal vai anexada ao e-mail.

## Principais endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /login | Autenticação (retorna o token JWT) |
| POST | /users | Cadastro de usuário (fica inativo) |
| GET | /admin/users | Lista de usuários (ADMIN) |
| PUT | /admin/users/{id} | Ativa/desativa e define o perfil (ADMIN) |
| GET | /dashboard | Totais por situação e vendas dos últimos 12 meses |
| GET | /orders | Lista paginada com filtros: `status`, `customer`, `start`, `end`, `page`, `size`, `sort` |
| GET | /orders/{id} | Detalhe do pedido (itens, anexos e histórico) |
| PUT | /orders/{id}/status | Altera a situação do pedido |
| POST | /orders/{id}/documents | Anexa um documento (PDF, PNG ou JPG, até 5MB) |
| GET | /orders/documents/{id} | Visualiza/baixa um documento |

## Logs

Os logs da aplicação (alterações de pedidos, anexos e envio de e-mails) ficam no console e em `server/logs/ecommerce.log`.
