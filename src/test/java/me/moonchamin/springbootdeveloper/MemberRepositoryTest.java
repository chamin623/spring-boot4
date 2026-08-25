// chap5. jpa 메서드 테스트
// main-Member, MemberRepository
// test-MemberRepositoryTest, insert-members, application
package me.moonchamin.springbootdeveloper;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MemberRepositoryTest {
    @Autowired
    MemberRepository memberRepository;

    @AfterEach
    public void cleanUp(){
        memberRepository.deleteAll();
    }

    // ---------- 조회 (select->find) ----------
    // given. 더미 데이터 삽입(jpa와 무관)
    // 테스트에서 발생한 db 변경 사항은 롤백됨
    @Sql("/insert-members.sql")
    @Test
    void getAllMembers() {
        // when
        // 조회 방법1. findAll(): 전체 조회
        List<Member> members = memberRepository.findAll(); // sql문 역할하는 jpa문

        // then
        assertThat(members.size()).isEqualTo(3); // 테스트 코드
    }

    @Sql("/insert-members.sql")
    @Test
    void getMemberById() {
        // when
        // 조회 방법2. findById(): id(기본키)로 조회
        // id=2 인 행 반환
        // L은 id의 타입 - Long
        Member member = memberRepository.findById(2L).get();

        // then
        assertThat(member.getName()).isEqualTo("B");
    }

    @Sql("/insert-members.sql")
    @Test
    void getMemberByName() {
        // when
        // 조회 방법3. 쿼리 메서드: 인터페이스 파일에 원하는 메소드명 작성 후 사용
        Member member = memberRepository.findByName("C").get();

        // then
        assertThat(member.getId()).isEqualTo(3);
    }

    // ---------- 추가 (insert->save) ----------
    // @Sql("/insert-members.sql") 사용 안함(더미 데이터 필요 없어서)
    @Test
    void saveMember() {
        // given
        Member member = new Member("A");

        // when
        // 추가 방법1. save(): 한 컬럼 추가
        memberRepository.save(member);

        // then
        assertThat(memberRepository.findById(1L).get().getName()).isEqualTo("A");
    }

    @Test
    void saveMembers() {
        // given
        List<Member> members = List.of(new Member("B"),
                new Member("C"));

        // when
        // 추가 방법2. saveAll(): 전체 추가
        memberRepository.flush(); // 영속성 컨텍스트와 실제 db 동기화(물론 커밋 필요)  -> 왜 여기 있지?
        memberRepository.saveAll(members);

        // then
        assertThat(memberRepository.findAll().size()).isEqualTo(2);
    }

    // ---------- 삭제 (delete->delete) ----------
    @Sql("/insert-members.sql")
    @Test
    void deleteMemberById() {
        // when
        // 삭제 방법1. deleteById(): id(기본키)로 삭제
        memberRepository.deleteById(2L);

        // then
        assertThat(memberRepository.findById(2L).isEmpty()).isTrue();
    }

    @Sql("/insert-members.sql")
    @Test
    void deleteAll() {
        // when
        // 삭제 방법2. deleteAll(): 전체 삭제
        memberRepository.deleteAll();

        // then
        assertThat(memberRepository.findAll().size()).isZero();
    }

    // ---------- 수정 (update->) ----------
    // 수정은 부가 작업 필요 - Member 스키마에 수정 메서드 추가
    // -> jpa가 변경 사항을 db에 자동 반영
    // @DataJpaTest 아니라면, @Transactional 필요
    @Sql("/insert-members.sql")
    @Test
    void update() {
        // given
        Member member = memberRepository.findById(2L).get();

        // when
        member.changeName("BC");

        // then
        assertThat(memberRepository.findById(2L).get().getName()).isEqualTo("BC");

        // member을 바꿨는데 memberRepository 값이 바뀐 이유
        // -> member는 단순한 복사본이 아님
        // -> 영속성 컨텍스트가 관리
        // -> 영속성 컨텍스트에서는 member와 memberRepository 컬럼을 동일시 -> 바뀐다면 동기화
    }
}