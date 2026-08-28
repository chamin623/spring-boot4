// 엔티티: db와 매핑되는 자바 객체
package me.moonchamin.springbootdeveloper.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // 엔티티로 지정
// 롬복의 애너테이션, 코드 감소 목적
@Getter // 게터 메소드 자동 생성
@NoArgsConstructor(access= AccessLevel.PROTECTED) // 기본 생성자 자동 생성
public class Article {
    @Id // 기본키로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 자동으로 1씩 증가
    @Column(name="id", updatable = false)
    private Long id;

    @Column(name="title", nullable = false)
    private String title;

    @Column(name="content", nullable = false)
    private String content;

    // 빌더 패턴으로 객체 생성
    // 빌더 패턴: 추후 생성자 작성 시, 매개변수가 어느 필드에 대한 건지 명시 -> 가독성 향상
    // -> 생성자 위에 입력하여 설정
    @Builder
    public Article(String title, String content){
        this.title=title;
        this.content=content;
    }

    // 블로그 글 수정 메서드 - (복습)crud 중 수정은 domain에 별도의 함수 추가 필요
    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
