# 🚀 MergeSkills KMP - Backend API (ATV1)

Este repositório contém a implementação da **Atividade Prática 1 (ATV1)** da disciplina de LDM. O objetivo do projeto foi expandir a API construída em sala de aula, aplicando os conceitos de roteamento modular no Ktor e comunicação com o banco de dados via Supabase.

## 📝 Sobre o Projeto

O projeto é o servidor backend para o aplicativo educacional **MergeSkills**. Nesta etapa, foram criadas rotas do tipo `GET` para consultar todas as tabelas mapeadas nos DTOs da aplicação, permitindo a leitura dos dados populados no banco relacional (PostgreSQL).

## 🛠️ Tecnologias Utilizadas

* **Kotlin**
* **Ktor Server** (Netty)
* **Supabase** (PostgREST)
* **Kotlinx Serialization**

## 📍 Endpoints Implementados

O roteamento principal delega as chamadas para arquivos de rotas modulares. Os seguintes endpoints foram implementados para leitura (GET):

* `GET /api/users` - Retorna a lista de usuários.
* `GET /api/courses` - Retorna a lista de cursos disponíveis.
* `GET /api/lessons` - Retorna todas as lições cadastradas.
* `GET /api/questions` - Retorna o banco de questões.
* `GET /api/lesson-progress` - Retorna o progresso dos usuários nas lições.
* `GET /api/question-attempts` - Retorna o histórico de tentativas das questões.

*(Endpoints adicionais como `GET /api/health`, `GET /api/courses/{id}/lessons` e rotas `POST` para criação de conteúdo desenvolvidas em aula também foram mantidas na arquitetura).*

## ⚙️ Como Executar o Servidor

1. Clone o repositório.
2. Na raiz do projeto, crie um arquivo chamado `local.properties`.
3. Adicione suas credenciais do Supabase no arquivo:
   ```properties
   SUPABASE_URL=sua_url_aqui
   SUPABASE_KEY=sua_chave_anon_aqui

### Isabela Chaves Pedroso | DSM 6
