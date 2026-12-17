import enums.Gender;
import enums.Province;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Course class.
 */
class CourseTest {

    /**
     * Creates a sample department.
     */
    private Department createDepartment() {
        return new Department("Computer Science");
    }

    /**
     * Creates a sample student.
     */
    private Student createStudent(Department department) {
        Address address = new Address(
                123, "Main Street", "Montreal",
                Province.QC, "A1B2C3"
        );

        return new Student("John Smith", Gender.MALE, address, department);
    }

    /**
     * Tests course construction.
     */
    @Test
    void constructor_createsCourse() {
        Department department = createDepartment();

        Course course = new Course("programming", 3, department);

        assertNotNull(course.getCourseId());
        assertEquals("Programming", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(department, course.getDepartment());
        assertTrue(course.getAssignments().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
    }

    /**
     * Tests assignment weight validation.
     */
    @Test
    void isAssignmentWeightValid_checksTotalWeight() {
        Course course = new Course("Programming", 3, createDepartment());

        course.addAssignment("Quiz", 20);
        course.addAssignment("Midterm", 30);
        course.addAssignment("Final", 50);

        assertTrue(course.isAssignmentWeightValid());
    }

    /**
     * Tests adding an assignment.
     */
    @Test
    void addAssignment_addsAssignmentToCourse() {
        Course course = new Course("Programming", 3, createDepartment());

        assertTrue(course.addAssignment("Quiz", 20));

        assertEquals(1, course.getAssignments().size());
        assertEquals("Quiz", course.getAssignments().get(0).getAssignmentName());
    }

    /**
     * Tests course registration and score placeholders.
     */
    @Test
    void registerStudent_addsStudentAndScorePlaceholders() {
        Department department = createDepartment();
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 40);

        Student student = createStudent(department);

        assertTrue(course.registerStudent(student));

        assertTrue(student.getRegisteredCourses().contains(course));
        assertEquals(1, course.getRegisteredStudents().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
        assertNull(course.getFinalScores().get(0));
    }

    /**
     * Tests weighted average calculation.
     */
    @Test
    void calcStudentsAverage_calculatesWeightedAverage() {
        Department department = createDepartment();
        Course course = new Course("Programming", 3, department);

        course.addAssignment("Quiz", 40);
        course.addAssignment("Final", 60);

        Student student = createStudent(department);
        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] averages = course.calcStudentsAverage();

        assertEquals(1, averages.length);
        assertEquals(86, averages[0]);
    }
}