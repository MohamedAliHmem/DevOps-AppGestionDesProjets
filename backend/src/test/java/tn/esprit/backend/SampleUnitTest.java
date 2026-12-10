package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SampleUnitTest {

    @Test
    void applicationClassShouldExist() {
        BackendApplication app = new BackendApplication();
        assertNotNull(app);
    }

    @Test
    void basicLogicShouldWork() {
        String expected = "DevOps-SonarQube";
        String actual = "DevOps-" + "SonarQube";
        assertEquals(expected, actual);
    }
}
