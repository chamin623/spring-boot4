package me.moonchamin.springbootdeveloper.controller;

import me.moonchamin.springbootdeveloper.domain.Article;
import me.moonchamin.springbootdeveloper.dto.AddArticleRequest;
import me.moonchamin.springbootdeveloper.dto.UpdateArticleRequest;
import me.moonchamin.springbootdeveloper.repository.BlogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest         // 테스트용 애플리케이션 컨텍스트
@AutoConfigureMockMvc   // MockMvc 생성 및 자동 구성
class BlogApiControllerTest {
    @Autowired
    protected MockMvc mockMvc;

    // ObjectMapper: 직렬화, 역직렬화
    // JSON <-> 자바 객체(DTO 등)
    // 예시 흐름: JSON -> DTO -> Entity
    @Autowired
    protected ObjectMapper objectMapper;

    @Autowired
    protected WebApplicationContext context;

    @Autowired
    BlogRepository blogRepository;

    @BeforeEach
    public void mockMvcSetUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context)
                .build();
        blogRepository.deleteAll();
    }

    // 블로그 글 추가 테스트 메서드
    // 실제 요청 흐름: JSON -> Spring이 DTO로 변환 -> Controller가 DTO를 경로대로 Service에 전달
    // -> Service에서 DTO를 Entity로 변환 -> Repository를 통해 DB에 저장 (JSON -> DTO -> Controller -> Service -> Entity -> DB)
    // 테스트 흐름: DTO 반영한 JSON 생성 -> JSON을 모의 전송 -> 결과를 받아 검증
    @DisplayName("addArticle: 블로그 글 추가에 성공한다.")
    @Test
    public void addArticle() throws Exception {
        // given. 임의의 요청 객체 생성
        // step1. 변수 생성
        final String url = "/api/articles";

        final String title = "title";
        final String content = "content";
        final AddArticleRequest userRequest = new AddArticleRequest(title, content);

        // step2. 객체 JSON 으로 직렬화 -> 요청 객체의 body
        final String requestBody = objectMapper.writeValueAsString(userRequest);

        // when. api에 요청 객체 전송
        ResultActions result = mockMvc.perform(post(url)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(requestBody));

        // then
        result.andExpect(status().isCreated()); // 모의 응답이 적절한지

        List<Article> articles = blogRepository.findAll(); // db에 반영이 되었는지

        assertThat(articles.size()).isEqualTo(1);
        assertThat(articles.get(0).getTitle()).isEqualTo(title);
        assertThat(articles.get(0).getContent()).isEqualTo(content);
    }

    // 블로그 글 목록 조회 테스트 메서드
    @DisplayName("findAllArticles: 블로그 글 목록 조회에 성공한다.")
    @Test
    public void findAllArticles() throws Exception {
        // given. 글 저장
        final String url = "/api/articles";
        final String title = "title";
        final String content = "content";

        // cf) blogService의 save() 사용하지 않는 이유: 글 추가 테스트가 아니기 때문에,
        // 임시 데이터 넣는 것까지 굳이 service 거쳐갈 필요 없이 바로 레포지토리에 추가하도록
        blogRepository.save(Article.builder()
                .title(title)
                .content(content)
                .build());

        // when. api 호출
        final ResultActions resultActions = mockMvc.perform(get(url)
                .accept(MediaType.APPLICATION_JSON));

        // then.
        resultActions
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].content").value(content))
                .andExpect(jsonPath("$[0].title").value(title));
    }

    // 블로그 글 조회 테스트 메서드
    @DisplayName("findArticle: 블로그 글 조회에 성공한다.")
    @Test
    public void findArticle() throws Exception {
        // given. 글 저장
        // api/article/1 처럼 적어도 동일한 결과가 나오긴 함
        final String url = "/api/articles/{id}";
        final String title = "title";
        final String content = "content";

        Article savedArticle = blogRepository.save(Article.builder()
                .title(title)
                .content(content)
                .build());

        // when. 글 조회
        final ResultActions resultActions = mockMvc.perform(get(url, savedArticle.getId()));

        // then
        resultActions
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value(content))
                .andExpect(jsonPath("$.title").value(title));
    }

    // 블로그 글 삭제 테스트 메서드
    @DisplayName("deleteArticle: 블로그 글 삭제에 성공한다.")
    @Test
    public void deleteArticle() throws Exception {
        // give. 글 저장
        final String url = "/api/articles/{id}";
        final String title = "title";
        final String content = "content";

        Article savedArticle = blogRepository.save(Article.builder()
                .title(title)
                .content(content)
                .build());

        // when. 글 삭제
        mockMvc.perform(delete(url, savedArticle.getId()))
                .andExpect(status().isOk());

        // then.
        List<Article> articles = blogRepository.findAll();
        assertThat(articles).isEmpty();
    }

    // 블로그 글 수정 테스트 메서드
    @DisplayName("updateArticle: 블로그 글 수정에 성공한다.")
    @Test
    public void updateArticle() throws Exception {
        // given
        // 글 생성하여 저장
        final String url = "/api/articles/{id}";
        final String content = "content";
        final String title = "title";

        Article savedArticle = blogRepository.save(Article.builder()
                .title(title)
                .content(content)
                .build());

        // 수정 dto 생성
        final String newContent = "new content";
        final String newTitle = "new title";

        UpdateArticleRequest request = new UpdateArticleRequest(newTitle, newContent);

        // when. 수정 dto 적용
        ResultActions result = mockMvc.perform(put(url, savedArticle.getId())
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(objectMapper.writeValueAsString(request)));

        // then.
        result.andExpect(status().isOk());

        Article article = blogRepository.findById(savedArticle.getId()).get();

        assertThat(article.getTitle()).isEqualTo(newTitle);
        assertThat(article.getContent()).isEqualTo(newContent);
    }
}