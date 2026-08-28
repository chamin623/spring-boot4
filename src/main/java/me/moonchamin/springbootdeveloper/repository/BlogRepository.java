// 인터페이스: db crud 할 때, 스프링 데이터 JPA 사용 가능하도록
package me.moonchamin.springbootdeveloper.repository;

import me.moonchamin.springbootdeveloper.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
}
