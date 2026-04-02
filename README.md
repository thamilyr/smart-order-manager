# 📦 Smart Order Manager

Sistema backend para gerenciamento inteligente de pedidos, desenvolvido em **Java com Spring Boot**, com foco em organização, priorização e escalabilidade no processamento de pedidos.

---

## 🚀 Sobre o Projeto

O **Smart Order Manager** é uma API REST que permite criar, listar e gerenciar pedidos com lógica de priorização baseada em critérios como:

- Score de prioridade (`priorityScore`)
- Janela de despacho (`dispatchWindow`)
- Categoria de tamanho (`sizeCategory`)

O objetivo é simular um sistema real de logística, aplicando boas práticas de arquitetura backend.

---

## 🧠 Funcionalidades

- Criar pedidos
- Listar pedidos
- Ordenação inteligente de pedidos
- Estrutura preparada para regras de negócio escaláveis
- API REST com JSON
- Separação em camadas (Controller, Service, Repository)

---

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- Banco de dados SQL (H2 / MySQL / PostgreSQL)
- Postman

---

## 📁 Estrutura do Projeto

smart-order-manager/
├── src/
│   ├── main/
│   │   ├── java/com/thamily/smart_order_manager/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── domain/
│   │   │   ├── dto/
│   │   │   ├── repository/
│   │   │   └── SmartOrderManagerApplication.java
│   │   └── resources/
│   │       ├── application.properties
├── pom.xml

---

## 📌 Exemplo de Request

### Criar Pedido (POST)

POST /orders

```json
{
  "customerName": "João Silva",
  "priorityScore": 8,
  "dispatchWindow": "2026-04-02T18:00:00",
  "sizeCategory": "MEDIUM"
}
