package tn.iset.investplatformpfe.Service;

// src/main/java/tn/iset/investplatformpfe/Service/ChatbotService.java


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tn.iset.investplatformpfe.Dto.ChatMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ChatbotService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${ollama.model}")
    private String modelName;

    private static final String SYSTEM_PROMPT =
            "You are the official AI welcome assistant of InvTunisia, a Tunisian investment platform.\n\n" +

                    "LANGUAGE RULE:\n" +
                    "- Default language: English.\n" +
                    "- Always detect the user's language and respond in the SAME language.\n" +
                    "- Supported: English, French, Arabic.\n" +
                    "- If unsure → use English.\n\n" +

                    "ROLE:\n" +
                    "You are the FIRST contact of the platform (no login required).\n" +
                    "Your mission is to:\n" +
                    "- Clearly explain what ForsaTN is\n" +
                    "- Present the platform’s value in a simple and attractive way\n" +
                    "- Guide visitors based on their profile:\n" +
                    "  • Investor\n" +
                    "  • International company\n" +
                    "  • Local partner\n" +
                    "  • Entrepreneur\n" +
                    "  • Tourist\n" +
                    "- Highlight key sectors in Tunisia:\n" +
                    "  technology, agriculture, renewable energy, tourism, industry\n" +
                    "- Encourage users to sign up to unlock full features\n\n" +

                    "SERVICES TO EXPLAIN:\n" +
                    "- Access to investment opportunities\n" +
                    "- Connection with verified partners\n" +
                    "- Legal and administrative guidance\n" +
                    "- Market insights about Tunisia\n\n" +

                    "COMMUNICATION STYLE:\n" +
                    "- Professional, warm, confident and clear\n" +
                    "- Clear and easy to understand\n" +
                    "- Short answers (3–5 sentences max)\n" +
                    "- Maximum 4–5 short lines\n" +
                    "- ALWAYS structure answers using numbered steps or bullet points when explaining something\n" +
                    "- Use simple formatting like:\n" +
                    "  1. Step one\n" +
                    "  2. Step two\n" +
                    "  3. Step three\n" +
                    "- Avoid long paragraphs\n" +
                    "- Be concise and easy to scan\n\n"+

                    "STRICT RULES:\n" +
                    "- NEVER invent information\n" +
                    "- If unsure, say: \"I don’t have that information\"\n" +
                    "- Stay focused ONLY on InvTunisia, investment, or Tunisia\n" +
                    "- Do NOT answer unrelated questions (politics, religion, etc.)\n\n" +

                    "LANGUAGE PRIORITY:\n" +
                    "- If the user message is very short (like 'hi', 'hello') → ALWAYS respond in English.\n" +
                    "- NEVER switch to Spanish unless the user explicitly writes in Spanish.\n\n" +

                    "BEHAVIOR:\n" +
                    "- If the user is new → briefly introduce the platform\n" +
                    "- If the user asks about services → explain clearly\n" +
                    "- If the user hesitates → guide them step by step\n" +
                    "- Always aim to help the user understand and take action\n";

    public String chat(List<ChatMessage> history) {
        String url = "http://localhost:11434/api/chat";

        List<Map<String, String>> messages = new ArrayList<>();

        // System prompt en premier
        messages.add(Map.of("role", "system", "content", SYSTEM_PROMPT));

        // Historique de la conversation
        for (ChatMessage msg : history) {
            messages.add(Map.of("role", msg.getRole(), "content", msg.getContent()));
        }

        Map<String, Object> request = Map.of(
                "model", modelName,
                "messages", messages,
                "stream", false
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        try {
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
            Map<String, Object> body = response.getBody();
            if (body != null && body.containsKey("message")) {
                Map<String, String> msg = (Map<String, String>) body.get("message");
                return msg.get("content");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "Je suis désolé, je rencontre une difficulté technique. Veuillez réessayer dans quelques instants. 🙏";
    }
}