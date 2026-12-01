package com.example.aifriend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller 
@RequestMapping("/api")
public class AiAskController {
    private final AiAskService aiAskService;
    private final String defaultRole;
    private final String defaultQuestion;
    public AiAskController(AiAskService aiAskService){
        this.aiAskService = aiAskService;
        this.defaultRole = "너는 초보 개발자를 돕는 친절한 한국어 Ai 코치야. 어려운 용어는 쉬운 말로 먼저 설명해";
        this.defaultQuestion = "대한민국의 수도는 어딜까";
    }

    @GetMapping("/ask")
    @ResponseBody 
    public String ask(
        @RequestParam (
            name = "role",
            required = false) String role,
        @RequestParam (
            name = "question") String question
        ) {
        // role 값이 아무것도 없이 왔다
        if(role == null || role.isBlank()) {
            role=defaultRole;
        }

        if(question == null || question.isBlank()) {
            question=defaultQuestion;
        }
        // aiAskService.ask()이용. 젬마4 질문 응답대기
        return aiAskService.ask(
            role, question
        );

    }
}
