package me.moonchamin.springbootdeveloper;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// @RestController: @Component의 자식 애너테이션
// 빈으로 등록 + 라우터 역할 (
@RestController
public class TestController {
    // @GetMapping: 매핑 (브라우저가 "/test"를 get으로 요청 시, 이 함수 실행)
    @GetMapping("/test")
    public String test(){
        return "Hello, world!";
    }
}
