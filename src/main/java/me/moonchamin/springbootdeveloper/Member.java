// Member: "엔티티", 스키마 정의, db와 매핑
package me.moonchamin.springbootdeveloper;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

// member 테이블에 접근하기 위한 객체
// 테이블, 클래스 간 별도의 매핑 필요 (MemberRepository)
@Getter
@Entity // jpa 엔티티로 지정 (클래스와 db 매핑)
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 기본 생성자
public class Member {

    @Id // 기본키로 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 기본키 1씩 자동 증가
    @Column(name = "id", updatable = false)
    private Long id;

    @Column(name = "name", nullable = false) // 변수와 db(name이라는 not null 컬럼) 매핑
    private String name;

    public Member(String name){
        this.name = name;
    }

    // chap5. jpa로 데이터 수정하기 위한 메서드
    public void changeName(String name) {
        this.name = name;
    }
}
