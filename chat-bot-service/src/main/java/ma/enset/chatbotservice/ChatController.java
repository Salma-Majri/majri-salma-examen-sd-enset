package ma.enset.chatbotservice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, ToolCallbackProvider tools) {
        this.chatClient = builder
                .defaultSystem("Tu es un assistant bancaire. Les montants sont en dirhams (DH). Réponds uniquement avec les données fournies par les outils.")
                .defaultToolCallbacks(tools)
                .build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam("question") String question) {
        return chatClient.prompt().user(question).call().content();
    }
}