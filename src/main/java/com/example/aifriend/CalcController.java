package com.example.aifriend;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller 
@ResponseBody 
public class CalcController {
    @GetMapping("/calc")
    public String calc() {
        float result = (float) 8/2*(2+2);
        return "8/2(2+2) = " + result;
    }
}
