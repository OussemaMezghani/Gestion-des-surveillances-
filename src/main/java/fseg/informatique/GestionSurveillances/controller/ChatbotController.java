package fseg.informatique.GestionSurveillances.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chatbot")
public class ChatbotController {

    @PostMapping
    public ResponseEntity<Map<String, String>> chat(@RequestBody Map<String, String> body) {
        String message = body.get("message");

        // TODO: appeler l'API OpenAI / autre LLM ici
        String reponseIA = appelerModeleIA(message);

        Map<String, String> result = new HashMap<>();
        result.put("reply", reponseIA);
        return ResponseEntity.ok(result);
    }

    private String appelerModeleIA(String messageUtilisateur) {
        // Ici tu fais un appel HTTP à l’API IA (avec WebClient, OkHttp, etc.)
        // et tu renvoies simplement la réponse texte.
        return "Exemple de réponse IA pour : " + messageUtilisateur;
    }
}

