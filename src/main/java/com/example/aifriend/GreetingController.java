package com.example.aifriend;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



// 요청한 웹브라우저에 문자열을 응답합니다.
@RestController 
public class GreetingController {
    
    // 요청방법 + 요청주소(URI: 부분주소)
    //      를 스프링컨트롤러의 메소드와 매핑
    @GetMapping("/hello")
    public String hello () {
        return "안농하세오? \n ( •̀ ω •́ )y";
    }
   
}