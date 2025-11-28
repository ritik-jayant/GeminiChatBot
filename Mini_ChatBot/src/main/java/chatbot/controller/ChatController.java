package chatbot.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import chatbot.dto.ChatRequest;
import chatbot.dto.ChatResponse;
import chatbot.service.IChatService;

@RestController
@RequestMapping("/api/chat")

public class ChatController {
	
	private final IChatService chatService;
	public ChatController(IChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest chatRequest) {
        return chatService.chat(chatRequest);

    }
}
