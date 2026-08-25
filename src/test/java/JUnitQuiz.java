// Quiz: AssertJ 라이브러리 도입(검증문 가독성 증가)
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class JUnitQuiz {
    @Test
    @DisplayName("quiz1")
    public void junitTest(){
        String name1 = "홍길동";
        String name2 = "홍길동";
        String name3 = "홍길은";

        // 1. 모든 변수가 null이 아닌지 확인
        // 2. name1과 name2가 같은지 확인
        // 3. name1과 name3이 다른지 확인

        assertThat(name1).isNotNull();
        assertThat(name2).isNotNull();
        assertThat(name3).isNotNull();
        assertThat(name1).isEqualTo(name2);
        assertThat(name1).isNotEqualTo(name3);
    }

    @Test
    @DisplayName("quiz2")
    public void junitTest2(){
        int number1=15;
        int number2=0;
        int number3=-5;

        // 1. number1은 양수인지
        // 2. number2는 0인지 확인
        // 3. number3은 음수인지 확인
        // 4. number1은 number2보다 큰지 확인
        // 5. number3은 number2보다 작은지 확인

        assertThat(number1).isPositive();
        assertThat(number2).isZero();
        assertThat(number3).isNegative();
        assertThat(number1).isGreaterThan(number2);
        assertThat(number3).isLessThan(number2);
    }
}
