# 🎮 dsList API

API desenvolvida em **Java + Spring Boot** para gerenciamento de listas de jogos.  
Projeto construído durante a **Semana SpringBoot da DevSuperior**.

---

## 📌 Tecnologias utilizadas
- Java 17+
- Spring Boot
- Maven
- JPA / Hibernate
- H2 Database (ambiente de teste)
- PostgreSQL (ambiente de desenvolvimento via Docker)

---

## ⚡ Endpoints

### Jogos
- **GET** `/games` → Lista todos os jogos
- **GET** `/games/{id}` → Busca um jogo pelo seu ID

### Listas
- **GET** `/list` → Lista todas as listas de jogos
- **GET** `/list/{id}/games` → Busca os jogos de uma lista específica

---

## 🛠️ Como rodar o projeto

### Pré-requisitos
- Java 17+
- Maven
- Docker (para rodar com PostgreSQL)

### Executando com H2 (banco em memória, ideal para testes)
```bash
spring.profiles.active=${APP_PROFILE:test}
```
### A API estará disponível em:
👉 http://localhost:8080

## 📂 Estrutura do projeto

src/
 └── main/
     ├── java/com/devsuperior/dslist   # Código fonte da API
     └── resources/                    # Configurações (application.properties, seed data etc.)

### 📜 Licença
Este projeto foi desenvolvido para fins de estudo durante o evento da DevSuperior
Sinta-se livre para usar e modificar.
