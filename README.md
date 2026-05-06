# GenAI – Spring Boot + Gemini + JOptionPane + H2

Projeto baseado na aula **M6_Spring_BOOT_Gemini** com os desafios resolvidos:

- ✅ **JOptionPane** para coletar a pergunta e exibir a resposta
- ✅ **H2** como banco em memória (sem MySQL)
- ✅ **Pergunta + Resposta** salvas automaticamente no banco
- ✅ API Key lida da variável de ambiente `GEMINI_API_KEY`

---

## 📁 Estrutura

```
acc.br.GenAi/
├── GenAiApplication.java       ← @SpringBootApplication + CommandLineRunner (JOptionPane)
├── ChatClientConfig.java       ← Bean do ChatClient
├── controller/
│   └── ChatController.java     ← GET /q?pergunta=... e GET /historico
├── model/
│   └── ChatLog.java            ← Entidade JPA (pergunta, resposta, dataHora)
├── repository/
│   └── ChatLogRepository.java  ← JpaRepository → H2
└── service/
    └── ChatService.java        ← Chama Gemini + salva no H2
```

---

## ⚙️ Configurar a variável de ambiente

### Windows (CMD)
```cmd
set GEMINI_API_KEY=sua_chave_aqui
```

### Windows (PowerShell)
```powershell
$env:GEMINI_API_KEY="sua_chave_aqui"
```

### Linux / macOS
```bash
export GEMINI_API_KEY=sua_chave_aqui
```

> Obtenha sua chave em: https://aistudio.google.com/

---

## 🚀 Executar

```bash
mvn spring-boot:run
```

Ao iniciar, o Spring Boot sobe o servidor e **abre automaticamente o JOptionPane** para você digitar sua pergunta.

---

## 🪟 Fluxo JOptionPane

```
1. Janela de INPUT  → usuário digita a pergunta
2. Janela de ESPERA → "Aguarde, consultando o Gemini..."
3. Janela de OUTPUT → exibe Pergunta + Resposta
4. Janela YES/NO    → "Deseja fazer outra pergunta?"
```

---

## 🗄️ Banco H2

| Campo      | Tipo          |
|------------|---------------|
| id         | BIGINT (PK)   |
| pergunta   | TEXT          |
| resposta   | TEXT          |
| data_hora  | DATETIME      |

**Console H2** (enquanto o app roda):
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:genaidb
User: sa  |  Password: (vazio)
```

---

## 🌐 Endpoints REST

| Método | URL                        | Descrição                        |
|--------|----------------------------|----------------------------------|
| GET    | `/q?pergunta=...`          | Faz uma pergunta ao Gemini       |
| GET    | `/historico`               | Lista todas as perguntas do H2   |
