Projeto de Back-end desenvolvido em **Java 17 + Spring Boot + MySQL + Postman** para o cenário de uma rede de lanchonetes multicanal.

---

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA
- Flyway
- MySQL 8+
- Swagger / OpenAPI
- Postman

---

## Estrutura


src/main/java/com/fastorderhub
├── api # controllers, handlers e DTOs
├── application # serviços/casos de uso
├── domain # entidades, enums e regras centrais
├── infrastructure # segurança e configuração


---

## Funcionalidades implementadas

- Cadastro e autenticação com JWT
- Perfis: ADMIN, GERENTE, ATENDENTE, COZINHA, CLIENTE
- Consulta de unidades e cardápio
- Controle de estoque por unidade
- Criação de pedido com `canalPedido`
- Filtro de pedidos por canal e status
- Pagamento mock (aprovado/recusado)
- Atualização de status do pedido
- Programa de fidelidade com consentimento
- Auditoria de ações
- Padrão de erro unificado
- Swagger/OpenAPI

---

## 1) Criar banco de dados

```sql
CREATE DATABASE fastorderhub CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
2) Variáveis de ambiente

Crie um arquivo .env com base no .env.example:

APP_DB_HOST=localhost
APP_DB_PORT=3306
APP_DB_NAME=fastorderhub
APP_DB_USERNAME=root
APP_DB_PASSWORD=root

JWT_SECRET=troque-esta-chave
JWT_EXPIRATION_SECONDS=3600

SERVER_PORT=8080
3) Rodar a aplicação
mvn clean spring-boot:run
4) Swagger
Swagger UI: http://localhost:8080/swagger-ui.html
OpenAPI JSON: http://localhost:8080/v3/api-docs
5) Usuários de teste
Perfil	Email	Senha
ADMIN	admin@fastorderhub.com
	Senha@123
GERENTE	gerente@fastorderhub.com
	Senha@123
ATENDENTE	atendente@fastorderhub.com
	Senha@123
COZINHA	cozinha@fastorderhub.com
	Senha@123
CLIENTE	cliente@fastorderhub.com
	Senha@123
6) Fluxo principal (Postman)
Login
Listar unidades
Consultar cardápio
Criar pedido com canalPedido
Consultar pedido
Processar pagamento mock
Atualizar status:
EM_PREPARO
PRONTO
ENTREGUE
7) Regras de negócio
canalPedido obrigatório: APP, TOTEM, BALCAO, PICKUP, WEB
Não permite pedido sem estoque
Pagamento mock:
.00 a .49 → aprovado
.50 a .99 → recusado
Pedido aprovado → PAGO
Pedido recusado → PAGAMENTO_RECUSADO
Fidelidade:
1 ponto por R$1 pago
exige consentimento
8) Postman

Coleção disponível em:

postman/FastOrderHub.postman_collection.json
9) Padrão de erros

Exemplo:

{
  "error": "VALIDACAO_INVALIDA",
  "message": "Um ou mais campos são inválidos.",
  "details": [
    {
      "field": "canalPedido",
      "issue": "campo obrigatório"
    }
  ],
  "timestamp": "2026-04-27T12:00:00Z",
  "path": "/pedidos",
  "requestId": "uuid"
}
Códigos utilizados
200 → sucesso
201 → criado
401 → não autenticado
403 → sem permissão
404 → não encontrado
409 → regra de negócio
422 → dados inválidos
10) Segurança e LGPD
Senhas com BCrypt
Autenticação via JWT
Controle por perfil (roles)
Minimização de dados
Não exposição de dados sensíveis
Consentimento na fidelidade
Auditoria de ações
11) Melhorias futuras
Integração com pagamento real
Sistema de promoções
Testes automatizados
Refresh token / logout
Observabilidade (logs e métricas)