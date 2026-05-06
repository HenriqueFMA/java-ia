package acc.br.GenAi;

import acc.br.GenAi.service.ChatService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.swing.*;

@SpringBootApplication
public class GenAiApplication {

    public static void main(String[] args) {
        // Habilita interface gráfica no Linux/headless
        System.setProperty("java.awt.headless", "false");
        SpringApplication.run(GenAiApplication.class, args);
    }

    @Bean
    public CommandLineRunner jOptionPaneLoop(ChatService chatService) {
        return args -> {
            while (true) {
                String pergunta = JOptionPane.showInputDialog(
                        null,
                        "Digite sua pergunta para o Gemini:",
                        "🤖 GenAI – Pergunta",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (pergunta == null) {
                    JOptionPane.showMessageDialog(null, "Até logo! 👋");
                    break;
                }

                if (pergunta.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Digite uma pergunta válida.",
                            "Aviso", JOptionPane.WARNING_MESSAGE);
                    continue;
                }

                String resposta;
                try {
                    resposta = chatService.perguntar(pergunta);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Erro: " + e.getMessage(),
                            "Erro", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                JOptionPane.showMessageDialog(
                        null,
                        "Pergunta:\n" + pergunta + "\n\nResposta:\n" + resposta,
                        "✅ Resposta do Gemini",
                        JOptionPane.INFORMATION_MESSAGE
                );

                int opcao = JOptionPane.showConfirmDialog(
                        null,
                        "Deseja fazer outra pergunta?",
                        "Continuar?",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcao != JOptionPane.YES_OPTION) break;
            }

            System.exit(0);
        };
    }
}