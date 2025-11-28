package chatbot.service;

import org.springframework.stereotype.Service;

import chatbot.LLM.GeminiClient;
import chatbot.dto.ChatRequest;
import chatbot.dto.ChatResponse;

@Service

public class IMPChatService implements IChatService{
	
	private final GeminiClient geminiClient;

    public IMPChatService(GeminiClient geminiClient) {
        this.geminiClient = geminiClient;
    }

	@Override
	public ChatResponse chat(ChatRequest chatRequest) {
		
		String usermessage = ChatRequest.getMessage();
		
		if (usermessage == null || usermessage.trim().isEmpty()) {
            return new ChatResponse("Please type a message first");
        }
		
		String llmReply = geminiClient.generateReply(usermessage);

        // Optional fallback
        
		
		return new ChatResponse(llmReply);
	}

}
