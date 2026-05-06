package acc.br.GenAi.service;

import acc.br.GenAi.model.ChatLog;
import acc.br.GenAi.repository.ChatLogRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatService {

    private final ChatClient chatClient;
    private final ChatLogRepository chatLogRepository;

    /**
     * Envia a pergunta para o Gemini, salva pergunta + resposta no H2 e retorna a resposta.
     */
    public String perguntar(String pergunta) {
        log.info("Enviando pergunta ao Gemini: {}", pergunta);

        String resposta = chatClient
                .prompt()
                .user(pergunta)
                .call()
                .content();

        // Salva no banco H2
        ChatLog log2 = ChatLog.builder()
                .pergunta(pergunta)
                .resposta(resposta)
                .build();
        chatLogRepository.save(log2);

        log.info("Resposta recebida e salva no H2.");
        return resposta;
    }

    /**
     * Retorna todo o histórico salvo no H2.
     */
    public List<ChatLog> historico() {
        return chatLogRepository.findAll();
    }
}
