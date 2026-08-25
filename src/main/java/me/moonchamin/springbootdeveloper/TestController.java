// chap3. 계층 간 상호작용: TestController, TestService, Member, MemberRepository
// chap4. 테스트 파일 자동 생성: TestControllerTest
package me.moonchamin.springbootdeveloper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// @RestController: @Component의 자식 애너테이션
// 빈으로 등록 + 라우터 역할 (
@RestController
public class TestController {
    @Autowired // @Autowired: TestService 빈 주입(사용)(DI)
    TestService testService;

    // @GetMapping: 매핑 (브라우저가 "/test"를 get으로 요청 시, 이 함수 실행)
    @GetMapping("/test")
    public List<Member> getAllMembers(){
        List<Member> members = testService.getAllMembers();
        return members;
    }
}
