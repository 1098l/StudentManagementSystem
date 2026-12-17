import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the assignment class.
 */
class AssignmentTest {

    /**
     * Tests assignment construction.
     */
    @Test
    void constructor_createsAssignment() {
        Assignment assignment = new Assignment("Midterm", 30);

        assertNotNull(assignment.getAssignmentId());
        assertEquals("Midterm", assignment.getAssignmentName());
        assertEquals(30, assignment.getWeight());
        assertTrue(assignment.getScores().isEmpty());
    }

    /**
     * Tests calculation of an assignment average.
     */
    @Test
    void calcAssignmentAvg_calculatesAverage() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        assertEquals(90.0, assignment.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests that null scores are ignored when calculating an average
     */
    @Test
    void calcAssignmentAvg_ignoresNullScores() {
        Assignment assignment = new Assignment("Quiz", 20);

        assignment.getScores().add(80);
        assignment.getScores().add(null);

        assertEquals(80.0, assignment.calcAssignmentAvg(), 0.001);
    }

    /**
     * Tests random score generation.
     */
    @Test
    void generateRandomScore_generatesValidScores() {
        Assignment assignment = new Assignment("Final", 50);

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            assertNotNull(score);
            assertTrue(score >= 0 && score <= 100);
        }
    }
}