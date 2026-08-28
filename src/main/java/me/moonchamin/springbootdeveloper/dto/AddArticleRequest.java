// DTO: 클라이언트가 보낸 요청 객체 정의 (내부에서 엔티티로 변환)
package me.moonchamin.springbootdeveloper.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import me.moonchamin.springbootdeveloper.domain.Article;

@NoArgsConstructor  // 기본 생성자 자동 생성
@AllArgsConstructor // 모든 필드값을 파라미터로 받는 생성자 자동 생성
@Getter             // 게터 메서드 자동 생성
public class AddArticleRequest {
    private String title;
    private String content;

    // 빌더 패턴 생성자를 사용해 객체 생성
    // DTO(요청 객체)를 엔티티로 변환
    public Article toEntity(){
        return Article.builder()
                .title(title)
                .content(content)
                .build();
    }
}
