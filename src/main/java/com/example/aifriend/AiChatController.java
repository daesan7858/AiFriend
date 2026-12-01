package com.example.aifriend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// 요청한 웹브라우저에 문자열을 응답합니다.
@RestController 
// 클래스 범위의 매핑함수가 선언되면 
// 컨트롤러를 찾는 부모서브폴더 공통주소
// http://localhost/api 주소가 자동생성
@RequestMapping("/api")
public class AiChatController {

    // ai채팅전문가 고용하여 ai채팅
    private final AiChatService aiChatService;
    // 여기 생성자는 컨트롤러꺼
    public AiChatController(AiChatService aiChatService) {
        System.out.println("AiChatController 생성자 실행");
        this.aiChatService = aiChatService;
    }

    // "http://localhost/api" + "/chat"
    @GetMapping("/chat")
    public String chat(
        @RequestParam(
            name="question",
            defaultValue = "안녕, 내 친구 진석") String question) {
        // return : 응답은 만들어 웹브라우저에 전송
        // chatClient.pormpt() ... : AI응답을 대기
        System.out.println("AiChatController: chat() - /chat매핑함수 실행");
        String chatMessage = aiChatService.chat(question);
        System.out.println("AiChatController: AiChatService.chat() 실행 - 젬마4 ai서버 응답호출");
        return chatMessage;
    }
    
}
