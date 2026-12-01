package com.example.aifriend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// 요청한 웹브라우저에 문자열을 응답합니다.
@Controller 
public class GreetingController {
    @GetMapping("/hello")
    public String hello () {
        return "index";
    }
    // 요청방법 + 요청주소(URI: 부분주소)
    //      를 스프링컨트롤러의 메소드와 매핑
    // @요청방법Mapping(/uri){...@GetMapping("...")
    //      웹브라우저에서 저보를 서버로 보냄
    // 서버에서 보낸정보를 추출(@RequestParam)
    
    @GetMapping("/greeting")
    @ResponseBody 
    public String getGreeting (
        @RequestParam(name = "name", defaultValue = "레이") String name,
        @RequestParam(name = "age", required = false) Integer age,
        @RequestParam(name = "address", required = false) String address) {

            if (age == null) {
                return "안녕, " + name + "! 반가워";
            }
            if (address == null) {
                return "안녕, " + name + "! 반가워" + age + " 살이구나.";
            }
            return "안녕, " + name + "! " + age + " 살이구나." + address + " 에 살고 있구나ヾ(•ω•`)o.";
            
        }

    // @PathVariable : 홈페이지 URI 경로에 바뀌는 데이터가 있는 경우
    @GetMapping("/hello/{ko}/{message}")
    @ResponseBody 
    public String pathHello(
        @PathVariable String ko, 
        @PathVariable String message) {
        
        return ko + " 인사말: " + message;
    }
    
}