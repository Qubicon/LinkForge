package ro.linkforge.core.link;

import org.junit.jupiter.api.RepeatedTest;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShortCodeGeneratorTest {
    private final ShortCodeGenerator generator = new ShortCodeGenerator();

    @RepeatedTest(10)
    void generatesEightBase62Characters() {
        String code = generator.next();
        assertTrue(code.matches("[A-Za-z0-9]{8}"), code);
    }

}
