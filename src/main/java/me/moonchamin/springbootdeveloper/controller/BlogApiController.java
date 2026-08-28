// 컨트롤러에서 전체 흐름을 보고, 각각의 메서드 정의는 dto, service 등에서 확인
package me.moonchamin.springbootdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.moonchamin.springbootdeveloper.domain.Article;
import me.moonchamin.springbootdeveloper.dto.AddArticleRequest;
import me.moonchamin.springbootdeveloper.dto.ArticleResponse;
import me.moonchamin.springbootdeveloper.dto.UpdateArticleRequest;
import me.moonchamin.springbootdeveloper.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController // HTTP Response Body 에 객체 데이터를 JSON 형식으로 반환하도록 함
public class BlogApiController {
    private final BlogService blogService;

    // 블로그 글 추가 메서드
    // HTTP 메서드가 POST일 때 전달받은 URL과 동일하면 메서드로 매핑
    // ResponseEntity: (spring 제공) HTTP 응답 전체를 표현하는 객체
    // @RequestBody:  요청 본문값 매핑 (@ObjectMapper을 내장)
    @PostMapping("/api/articles")
    public ResponseEntity<Article> addArticle(@RequestBody AddArticleRequest request){
        // 요청받은 dto 저장 - service의 save() 사용
        Article savedArticle = blogService.save(request);

        // 요청한 자원이 성공적으로 생성되었으며 저장된 블로그 글 정보를 응답 객체에 담아 전송
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedArticle);
    }

    // 블로그 글 목록 조회 메서드
    // (post가 아닌 get이어도 dto 필요 - 응답용)
    @GetMapping("/api/articles")
    public ResponseEntity<List<ArticleResponse>> findAllArticles() {
        // 응답용 dto 객체 생성 - service의 findAll() 사용
        List<ArticleResponse> articles = blogService.findAll()
                .stream()
                .map(ArticleResponse::new)
                .toList();

        return ResponseEntity.ok()
                .body(articles);
    }

    // 블로그 글 조회 메서드
    // @PathVariable: url에서 값을 가져옴
    /* cf) id 값을 body에 적고, dto로 받도록 하지 않는 이유
     -> DTO는 데이터를 받기 위한 필수 도구가 아님
     -> 여러 데이터를 하나의 객체로 묶어서 전달할 필요가 있을 때 DTO를 사용하는 것
     -> RESTful API는 리소스 구별을 위한 값(article, id 등)을 path에 둔다
     */
    @GetMapping("/api/articles/{id}")  // cf) article이 복수인 이유(의미): 1차로 전체 글을 가져오기 때문
    public ResponseEntity<ArticleResponse> findArticle(@PathVariable long id) {
        Article article = blogService.findById(id);

        // cf) 블로그 글 목록 조회와 달리 body에 new를 하는 이유:
        // 글 목록 조회는 articles 변수 생성하면서 map()으로 이미 new 했음
        return ResponseEntity.ok()
                .body(new ArticleResponse(article));
    }

    // 블로그 글 삭제 메서드
    @DeleteMapping("api/articles/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable long id) {
        blogService.delete(id);

        return ResponseEntity.ok()
                .build();
    }

    // 블로그 글 수정 메서드
    @PutMapping("api/articles/{id}")
    public ResponseEntity<Article> updateArticle(@PathVariable long id,
                                                 @RequestBody UpdateArticleRequest request) {
        Article updatedArticle = blogService.update(id, request);

        return ResponseEntity.ok()
                .body(updatedArticle);
    }
}
