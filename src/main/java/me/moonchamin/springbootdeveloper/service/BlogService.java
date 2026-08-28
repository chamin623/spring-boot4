// service: 요청을 엔티티로 변환하여 db에 저장, dto, repository 메소드를 이용
package me.moonchamin.springbootdeveloper.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.moonchamin.springbootdeveloper.domain.Article;
import me.moonchamin.springbootdeveloper.dto.AddArticleRequest;
import me.moonchamin.springbootdeveloper.dto.UpdateArticleRequest;
import me.moonchamin.springbootdeveloper.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor // final 이 붙거나 @NotNull 이 붙은 필드의 생성자 자동 생성
@Service // 빈으로 등록
public class BlogService {
    private final BlogRepository blogRepository;

    // 블로그 글 추가 메서드
    // dto, repository 의 메소드 이용
    // (요청은 여기로 바로 오지 않고 dto 객체 중 하나로 들어오기 때문에, 여기서는 dto를 받는 게 요청을 받는 것)
    // dto 요청 객체를 엔티티로 바꿔서 레포지토리(db)에 저장
    public Article save(AddArticleRequest request) {
        return blogRepository.save(request.toEntity());
    }

    // 블로그 글 목록 조회 메서드
    public List<Article> findAll(){
        return blogRepository.findAll();
    }

    // 블로그 글 조회 메서드
    public Article findById(Long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id)); // 못찾은 경우 예외처리 필수
    }

    // 블로그 글 삭제 메서드
    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    // 블로그 글 수정 메서드 - 수정만의 특징은 chap5에서 설명
    // id는 path에서, 수정 정보는 dto에서 얻음
    @Transactional // 트랜잭션 메서드 - 함수를 하나의 트랜잭션으로 묶음
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found: " + id));

        // update는 레포지토리 기본 제공 함수 아님 -> domain에서 별도로 정의한 함수 사용
        article.update(request.getTitle(), request.getContent());

        return article;
    }
}
