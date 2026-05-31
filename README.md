# FATEC CRUD App

Aplicativo Android nativo desenvolvido como trabalho acadêmico da **FATEC**.  
Consome uma API REST para gerenciamento de **Clientes** e **Pedidos**.

---

## Tecnologias

| Camada | Tecnologia |
|--------|-----------|
| Linguagem | Kotlin |
| UI | XML Layouts + `findViewById` |
| HTTP | Retrofit 2.11 + Gson Converter |
| Assíncrono | Kotlin Coroutines (`lifecycleScope`) |
| Banco de Dados | PostgreSQL (Supabase) |
| API Backend | Node.js hospedada no Render |

---

## Funcionalidades

### Clientes
- Listar todos os clientes
- Cadastrar novo cliente
- Atualizar cliente por ID
- Deletar cliente por ID (com confirmação)

### Pedidos
- Listar todos os pedidos
- Cadastrar novo pedido
- Atualizar pedido por ID
- Deletar pedido por ID (com confirmação)

---

## Estrutura do Projeto

```
app/src/main/java/com/example/fatec_crud_app/
│
├── model/
│   ├── Cliente.kt          # Data class: id, nome, email
│   └── Pedido.kt           # Data class: id, cliente_id, descricao, valor, cliente_nome
│
├── network/
│   ├── ApiService.kt       # Interface Retrofit com os 8 endpoints
│   └── RetrofitClient.kt   # Singleton com OkHttpClient (timeout 60s)
│
├── adapter/
│   ├── ClienteAdapter.kt   # RecyclerView adapter para clientes
│   └── PedidoAdapter.kt    # RecyclerView adapter para pedidos
│
├── BaseActivity.kt             # Habilita seta de voltar em todas as sub-telas
├── SplashActivity.kt           # Tela de abertura (2s)
├── MenuActivity.kt             # Menu principal
├── ClientesMenuActivity.kt     # Menu de operações de clientes
├── ListarClientesActivity.kt
├── CadastrarClienteActivity.kt
├── AtualizarClienteActivity.kt
├── DeletarClienteActivity.kt
├── PedidosMenuActivity.kt      # Menu de operações de pedidos
├── ListarPedidosActivity.kt
├── CadastrarPedidoActivity.kt
├── AtualizarPedidoActivity.kt
└── DeletarPedidoActivity.kt
```

---

## API

**URL de produção:** `https://fatec-crud-api.onrender.com`

### Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/clientes` | Lista todos os clientes |
| POST | `/clientes` | Cria novo cliente |
| PUT | `/clientes/:id` | Atualiza cliente |
| DELETE | `/clientes/:id` | Remove cliente |
| GET | `/pedidos` | Lista todos os pedidos |
| POST | `/pedidos` | Cria novo pedido |
| PUT | `/pedidos/:id` | Atualiza pedido |
| DELETE | `/pedidos/:id` | Remove pedido |

---

## Como rodar

### Pré-requisitos
- Android Studio instalado
- Emulador Android configurado (API 24+)

### Passos
1. Clone ou abra o projeto no Android Studio
2. Aguarde o **Gradle Sync** terminar
3. Selecione um emulador no seletor de device
4. Clique em **▶ Run** (`Shift + F10`)

> **Observação:** A API no Render usa o plano gratuito e hiberna após ~15 min de inatividade.  
> Se a primeira requisição falhar, aguarde 20-30 segundos e tente novamente.

---

## Configuração de rede

O arquivo `res/xml/network_security_config.xml` libera tráfego HTTP para `10.0.2.2`  
(endereço do localhost da máquina no emulador Android), útil para testes locais.

Para alternar entre ambiente local e produção, edite `RetrofitClient.kt`:

```kotlin
// Local (emulador)
private const val BASE_URL = "http://10.0.2.2:3000/"

// Produção
private const val BASE_URL = "https://fatec-crud-api.onrender.com/"
```

---

## Banco de Dados

- **Supabase** (PostgreSQL)
- Conexão via **pooler Transaction Mode** (porta 6543) para compatibilidade com o Render (IPv4)
- Tabelas: `clientes`, `pedidos`

---

## Requisitos do Sistema

| Item | Versão |
|------|--------|
| minSdk | 24 (Android 7.0) |
| targetSdk | 36 |
| Kotlin | 2.0.21 |
| AGP | 9.0.1 |