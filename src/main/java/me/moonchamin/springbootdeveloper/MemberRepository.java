// MemberRepository: "사용자 상호작용", 연결된 데이터 crud, jpaRepository 인터페이스 이용
package me.moonchamin.springbootdeveloper;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> { // 상속받을 때, <엔티티명, 기본키 타입>
    // 쿼리 메소드: 추후 구현 안해도 사용 가능
    // @Query("select m from Member m where m.name = ?1")
    Optional<Member> findByName(String name);
}
