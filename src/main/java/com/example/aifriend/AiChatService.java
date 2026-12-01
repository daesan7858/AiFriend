package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

// /api/chat 요청에 의한 AI대화를 처리
@Service 
public class AiChatService {
    // 스프링서버가 ai클라이언트 역할을 할 변수 선언
    // 2. 컨트롤러 생성자로 초기화
    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder builder) {
        System.out.println("AiChatService: 생성자 실행");

        this.chatClient = builder.build();
        System.out.println("AiChatService: chatClient 생성");
    }
    
    public String chat(String question) {
        // return : 응답은 만들어 웹브라우저에 전송
        // chatClient.pormpt() ... : AI응답을 대기
        System.out.println("AiChatController로부터 위임받은 젬마4 ai서버 연결");

        String chatMessage = chatClient.prompt()
                         .user(question)
                         .call()
                         .content();
        
        System.out.println("젬마4 ai서버와 통신 응답결과");

        System.out.println("위임받은 AiChatController로 ai 응답결과 반환");
        return chatMessage;
    }
}
