package fseg.informatique.GestionSurveillances.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.*;

@Service
public class ChatService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public String ask(String userMessage) {
        // Corps JSON attendu par l’API OpenAI /chat/completions
        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4.1-mini");   // ou autre modèle supporté
        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of(
                "role", "user",
                "content", userMessage
        ));
        body.put("messages", messages);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.POST,
                    entity,
                    Map.class
            );

            // Récupérer le texte dans choices[0].message.content
            Map responseBody = response.getBody();
            if (responseBody == null) {
                return "Erreur : réponse vide de l'IA.";
            }

            List choices = (List) responseBody.get("choices");
            if (choices == null || choices.isEmpty()) {
                return "Erreur : aucune réponse de l'IA.";
            }

            Map firstChoice = (Map) choices.get(0);
            Map msg = (Map) firstChoice.get("message");
            String content = (String) msg.get("content");
            return content != null ? content : "Réponse vide.";
        } catch (RestClientException ex) {
            ex.printStackTrace();
            return "Erreur côté serveur lors de l'appel au chatbot.";
        }
    }
}
