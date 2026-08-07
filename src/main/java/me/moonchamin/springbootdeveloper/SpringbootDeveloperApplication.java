// 이 파일에서 스프링 부트가 시작
package me.moonchamin.springbootdeveloper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication
// -> 스프링부트 사용에 필요한 기본 설정 해줌
// -> 부모 애너테이션: SpringBootConfiguration, ComponentScan, EnableAutoConfiguration, ...
@SpringBootApplication
public class SpringbootDeveloperApplication {

    public static void main(String[] args) {
        // run(): 앱 실행
        // 인수1: 앱의 메인 클래스
        // 인수2: 커멘드라인의 인수들
        SpringApplication.run(SpringbootDeveloperApplication.class, args);

    }

}
