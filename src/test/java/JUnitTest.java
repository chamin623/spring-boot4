import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// @Test
// -> Junit은 테스트끼리 영향 주지 않도록
// -> 각 테스트 실행마다 실행 객체 생성, 테스트 종료 시 실행 객체 삭제
public class JUnitTest {
    @DisplayName("1 + 2는 3이다") // 테스트 이름
    @Test
    public void junitTest(){
        int a=1;
        int b=2;
        int sum=3;

        Assertions.assertEquals(sum, a+b); // 값이 같은지 확인 (검증문)
    }
}
