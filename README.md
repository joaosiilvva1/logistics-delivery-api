# 🚚 Logistics Delivery API

Uma **API REST profissional** para gerenciamento de pedidos e logística de entregas.

O projeto foi desenvolvido utilizando **Java 21** e **Spring Boot**, com foco em boas práticas de desenvolvimento backend, arquitetura em camadas e infraestrutura moderna com containers.

A aplicação simula um sistema real de gerenciamento de pedidos, permitindo controlar o ciclo de vida de entregas desde a criação até a finalização.

---

# 🚀 Tecnologias Utilizadas

| Tecnologia | Descrição |
|-----------|-----------|
| Java 21 | Linguagem principal do projeto |
| Spring Boot | Framework para desenvolvimento de APIs |
| Spring Data JPA | Persistência de dados |
| Hibernate | ORM para mapeamento objeto-relacional |
| PostgreSQL | Banco de dados relacional |
| Docker | Containerização da aplicação |
| Docker Compose | Orquestração do ambiente de desenvolvimento |
| Flyway | Versionamento e migração do banco |
| Bean Validation | Validação de dados |
| Maven | Gerenciador de dependências |

---

# 🏗 Arquitetura do Projeto

A aplicação segue o padrão de **arquitetura em camadas**, muito utilizado em aplicações backend modernas.

Controller → Camada responsável pelos endpoints REST  

Service → Camada responsável pelas regras de negócio  

Repository → Camada responsável pelo acesso ao banco de dados  

Essa estrutura garante:

- separação de responsabilidades
- código mais organizado
- facilidade de manutenção
- escalabilidade

---

# 📦 Modelo de Dados

## Pedido

Pedido  
├── id  
├── clienteNome  
├── enderecoEntrega  
├── valorTotal  
├── status  
└── dataCriacao  

### Status do Pedido

- PENDENTE  
- COLETADO  
- EM_TRANSITO  
- ENTREGUE  
- CANCELADO  

Esse fluxo representa o **ciclo de vida de uma entrega dentro do sistema logístico**.

---

# 📡 Endpoints da API

## Criar pedido

POST /pedidos

## Listar pedidos

GET /pedidos

## Buscar pedido por ID

GET /pedidos/{id}

## Atualizar pedido

PUT /pedidos/{id}

## Cancelar pedido

DELETE /pedidos/{id}

---

# 🐳 Executando o Projeto

## 1️⃣ Pré-requisitos

Você precisa ter instalado:

- Java 21
- Docker
- Maven

---

## 2️⃣ Clonar o repositório

git clone https://github.com/joaosiilvva1/logistics-delivery-api.git

---

## 3️⃣ Iniciar o banco de dados

docker compose up -d

Isso irá iniciar o **PostgreSQL em container** utilizando Docker.

---

## 4️⃣ Executar a aplicação

./mvnw spring-boot:run

---

# 🌐 Acessar a API

Após iniciar a aplicação, ela estará disponível em:

http://localhost:8080

---

# 📈 Diferenciais do Projeto

✔ Arquitetura em camadas bem definida  
✔ Simulação de sistema logístico real  
✔ Banco de dados containerizado com Docker  
✔ Versionamento de banco com Flyway  
✔ Validação de dados com Bean Validation  
✔ Estrutura preparada para evolução

---

# 🚀 Próximas melhorias

- Autenticação com JWT
- Rastreamento de pedidos
- Paginação de resultados
- Documentação com Swagger
- Testes automatizados

---

# 👨‍💻 Autor

Desenvolvido por **João Vitor** como parte da evolução contínua em **Backend Java e Engenharia de Software**.

---

⭐ Se este projeto foi útil para você, considere deixar uma estrela no repositório.
