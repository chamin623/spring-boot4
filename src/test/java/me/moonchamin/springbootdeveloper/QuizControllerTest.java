package me.moonchamin.springbootdeveloper;

import me.moonchamin.springbootdeveloper.Code;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class QuizControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    private WebApplicationContext context;

    @Autowired
    private ObjectMapper objectMapper; // ObjectMapper: 객체와 JSON 간의 변환 처리

    @BeforeEach
    public void mockMvcSetUp(){
        this.mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @DisplayName("quiz(): GET /quiz?code=1 이면 응답 코드는 201, 응답 본문은 Created!를 리턴한다.")
    @Test
    public void getQuiz1() throws Exception {
        // given
        final String url1 = "/quiz";

        // when
        final ResultActions result = mockMvc.perform(get(url1).param("code", "1"));

        // then
        result
                .andExpect(status().isCreated())
                .andExpect(content().string("Created!"));
    }

    @DisplayName("quiz(): GET /quiz?code=2 이면 응답 코드는 400, 응답 본문은 Bad Request!를 리턴한다.")
    @Test
    public void getQuiz2() throws Exception {
        // given
        final String url2 = "/quiz";

        // when
        final ResultActions result2 = mockMvc.perform(get(url2).param("code", "2"));

        // then
        result2
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Bad Request!"));
    }

    //////////////////////////////////
    // get: 데이터가 url 파라미터에 위치
    //  -> perform(get(url).param("code", "1"))
    // post: 데이터가 본문에 위치
    //  -> perform(get(url).contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValuAsString(new Code(1))))
    //  -> 본문은 JSON이기 때문
    //////////////////////////////////


    @DisplayName("quiz(): POST /quiz?code=1 이면 응답 코드는 403, 응답 본문은 Forbidden!를 리턴한다.")
    @Test
    public void postQuiz1() throws Exception {
        // given
        final String url1 = "/quiz";

        // when
        final ResultActions result1 = mockMvc.perform(post(url1)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Code(1)))
                );

        // then
        result1
                .andExpect(status().isForbidden())
                .andExpect(content().string("Forbidden!"));
    }

    @DisplayName("quiz(): POST /quiz?code=13 이면 응답 코드는 200, 응답 본문은 OK!를 리턴한다.")
    @Test
    public void postQuiz13() throws Exception {
        // given
        final String url2 = "/quiz";

        // when
        final ResultActions result2 = mockMvc.perform(post(url2)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(new Code(13)))
        );

        // then
        result2
                .andExpect(status().isOk())
                .andExpect(content().string("OK!"));
    }
}
