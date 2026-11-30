package com.example.aifriend;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ChatController {
    // 1. 채팅클라이언트(챗봇웹화면같은) 선언
    private final ChatClient chatClient;
    // 2. 생성자에서 채팅클라이언트 초기화
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }
    // 3. Get방법 채팅매핑함수 정의
    //  웹브라우저의 질문을 받는다.
    @GetMapping("/chat")
    public String chat() {
        // 4. 채팅프롬프트 변수 선언
        // 5. 시스템 프롬프트 작성 및 등록
       
        /*

        var prompt = chatClient.prompt(); // var : 뒷 데이터에 따라 자동으로 데이터 타입 변경
                                                // (단, 멤버변수엔 못씀 / 지역변수에선 적극적으로 활용할 것)
        // 6. 유저 프롬프트(실제 하고 질문) 작성 및 등록
        String question = "안녕하세요😁";
        var aiRequest = prompt.user(question);

        // 7. AI서버로 전송 응답대기
        var result = aiRequest.call();

        // 8. AI응답내용 출력
        String callContent = result.content();

        // 9. 또는 요청한 웹브라우저(웹클라이언트)에게 ai결과 응답보냄
        return callContent;

        */

        // ---------------------------------------
        // 위 일련의 과정을 한 줄로 줄이면
         return chatClient
                .prompt()
                .user("안녕하세요😁")
                .call()
                .content();
        // 와 동일
    }

    @GetMapping("/talk") 
    public String talk(
        @RequestParam(name="question") // <<html에 있는 name의 값을 가져옴
        String question
        ) {
        // 1. 프롬프트 객체를 만듦
        // 2. 시스템 프롬프트로 AI역할 설정
        // 3. 유저프롬프트로 유저의 실제 AI 질문 설정
        // 4. ai서버로 프롬프트 전송 그리고 응답대기
        // 5. 응답결과 리턴
        String role = "너는 초보 개발자를 돕는 친절한 한국인 코치야. 어려운 용어는 먼저 풀어서 설명해줘.";
        String tellme = "좋은 프롬프트 만들기를 예제를 통해서 설명해줘.";
        return chatClient
                .prompt()
                .system(role)
                .user(tellme)
                .call()
                .content();
    }

}
