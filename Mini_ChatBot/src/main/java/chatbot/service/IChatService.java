package chatbot.service;

import chatbot.dto.ChatRequest;
import chatbot.dto.ChatResponse;

public interface IChatService {
	
	
	/**
     * Handles a chat request from the user and returns the AI's reply
     * @param chatRequest contains the user's message
     * @return ChatResponse containing the AI/LLM reply
     */
    ChatResponse chat(ChatRequest chatRequest);
	

}
