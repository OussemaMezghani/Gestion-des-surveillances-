package fseg.informatique.GestionSurveillances.controller;

import fseg.informatique.GestionSurveillances.dto.ChatRequest;
import fseg.informatique.GestionSurveillances.dto.ChatResponse;
import fseg.informatique.GestionSurveillances.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3001")  // adapte au port de ton front
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String reply = chatService.ask(request.getMessage());
        return ResponseEntity.ok(new ChatResponse(reply));
    }
}
