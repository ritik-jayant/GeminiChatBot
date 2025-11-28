package chatbot.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ChatResponse {
	
	
	private String reply;
	
	

	public String getReply() {
		return reply;
	}



	public void setReply(String reply) {
		this.reply = reply;
	}



	public ChatResponse(String reply) {
		super();
		this.reply = reply;
	}
	
	


}
