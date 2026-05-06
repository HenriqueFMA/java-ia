package acc.br.GenAi.controller;

import acc.br.GenAi.model.ChatLog;
import acc.br.GenAi.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

  
    @GetMapping("/q")
    public ResponseEntity<String> perguntar(@RequestParam String pergunta) {
        return ResponseEntity.ok(chatService.perguntar(pergunta));
    }

  
    @GetMapping("/historico")
    public ResponseEntity<List<ChatLog>> historico() {
        return ResponseEntity.ok(chatService.historico());
    }
}
