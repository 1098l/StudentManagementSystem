import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Util class.
 */
class UtilTest {

    /**
     * Tests conversion to title case.
     */
    @Test
    void toTitleCase_convertsToTitleCase() {
        assertEquals("Computer Science", util.Util.toTitleCase("computer science"));

        assertEquals("Hello World", util.Util.toTitleCase("HELLO WORLD"));
    }

    /**
     * Tests handling of multiple spaces.
     */
    @Test
    void toTitleCase_handlesMultipleSpaces() {
        assertEquals("Computer Science", util.Util.toTitleCase("computer    science"));
    }

    /**
     * Tests null and empty string inputs.
     */
    @Test
    void toTitleCase_handlesEmptyAndNullInputs() {
        assertNull(util.Util.toTitleCase(null));
        assertEquals("", util.Util.toTitleCase(""));
    }
}