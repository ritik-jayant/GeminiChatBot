package chatbot.dto;


public class ChatRequest {
	
	private static String message;

	
	
	public static String getMessage() {
		return message;
	}



	public void setMessage(String message) {
		this.message = message;
	}



	public ChatRequest(String message) {
		super();
		this.message = message;
	}

}
