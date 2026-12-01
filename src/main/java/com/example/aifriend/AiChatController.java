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

    // "http://localhost/api" + "/chat"
    @GetMapping("/chat")
    public String chat(
        @RequestParam(
            name="question",
            defaultValue = "안녕, 내 친구 진석아") String question) {
        return "서버가 받은 질문 : " + question;
    }
    
}
