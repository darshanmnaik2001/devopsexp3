import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {

    @Test
    public void testAddition() {
        double expectedSum = 5.0;
        double actualsum = 2.0 + 3.0;

        assertEquals(expectedSum, actualsum, 0.01);
    }
}