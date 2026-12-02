# ERP Financeiro — Backend (Spring Boot)

API REST em desenvolvimento para um sistema de ERP focado em gestão financeira e orçamentária (Lançamentos, Orçamentos e Contas a Receber), construído com **Java 21** e **Spring Boot** seguindo a arquitetura **MVC**.

---

## 🛠️ Tecnologias Utilizadas

* **Java 21**
* **Spring Boot** (Maven)
* **Spring Web** (API REST e servidor Tomcat embutido)
* **Spring Data JPA / Hibernate** (ORM e comunicação com o banco)
* **H2 Database** (Banco de dados relacional em memória para desenvolvimento)
* **Lombok** (Redução de código *boilerplate* como getters, setters e construtores)
* **Spring Boot DevTools** (Reinicialização automática durante o desenvolvimento)

---

## 📁 Estrutura de Pacotes (MVC)

```text
src/main/java/com/suaempresa/erp/
├── config/       # Configurações globais (ex: CORS)
├── controller/   # Endpoints da API REST (em breve)
├── dto/          # Objetos de transferência de dados (em breve)
├── model/        # Entidades JPA que representam as tabelas do banco
├── repository/   # Interfaces de acesso a dados (Spring Data JPA)
└── service/      # Regras de negócio (próximo passo)
```

---

## ✅ Progresso Atual

### 1. Configuração e Infraestrutura
* **`application.yaml`**: Configurado para rodar o banco **H2 em memória** (`jdbc:h2:mem:erpdb`), com console web habilitado e exibição de SQL no terminal.
* **`config/CorsConfig.java`**: Configuração global de CORS liberando requisições do frontend React rodando em `http://localhost:5173` para os métodos `GET`, `POST`, `PUT`, `DELETE` e `OPTIONS`.

### 2. Camada Model (`model/`)
Entidades criadas e mapeadas automaticamente no banco H2:
* **`Lancamento`** (`lancamentos`): Controle de entradas e saídas (`id`, `data`, `descricao`, `categoria`, `tipo`, `valor`).
* **`Orcamento`** (`orcamentos`): Registro de orçamentos para clientes (`id`, `nomeCliente`, `itens`, `valorTotal`, `dataEmissao`, `status`).
* **`ContaReceber`** (`contas_receber`): Controle de recebíveis (`id`, `valor`, `vencimento`, `status`) com relacionamento **`@OneToOne`** ligado a `Orcamento` (`orcamento_id`).

### 3. Camada Repository (`repository/`)
Interfaces estendendo `JpaRepository`:
* **`LancamentoRepository`**: CRUD básico + consulta personalizada `findByTipo(String tipo)`.
* **`ContaReceberRepository`**: CRUD básico + consulta personalizada `findByStatus(String status)`.
* **`OrcamentoRepository`**: CRUD básico.

---

## 🚀 Como Rodar o Projeto Localmente

1. Clone o repositório e abra o projeto no **IntelliJ IDEA**.
2. Aguarde o Maven baixar as dependências do `pom.xml`.
3. Execute a classe principal do Spring Boot (servidor sobe na porta `8080`).
4. Para visualizar as tabelas no banco em memória, acesse o console do H2 no navegador:
    * **URL:** `http://localhost:8080/h2-console`
    * **JDBC URL:** `jdbc:h2:mem:erpdb`
    * **Usuário e Senha:** conforme definido no seu `application.yaml`.

---

## 📌 Próximos Passos

* [ ] Implementar a camada **`service/`** começando pelo `LancamentoService` (regras de negócio e validações).
* [ ] Criar a automação de regras entre `Orcamento`, `ContaReceber` e `Lancamento`.
* [ ] Implementar a camada **`controller/`** expondo os endpoints REST (`/api/lancamentos`, `/api/orcamentos`, `/api/contas-receber`).
* [ ] Integrar e testar as requisições com o frontend em **React**.
