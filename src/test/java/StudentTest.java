import enums.Gender;
import enums.Province;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Student class.
 */
class StudentTest {

    /**
     * Creates a sample address.
     */
    private Address createAddress() {
        return new Address(123, "Main Street", "Montreal", Province.QC, "A1B2C3");
    }

    /**
     * Creates a sample department.
     */
    private Department createDepartment() {
        return new Department("Computer Science");
    }

    /**
     * Tests student construction.
     */
    @Test
    void constructor_createsStudent() {
        Department department = createDepartment();

        Student student = new Student("john smith", Gender.MALE, createAddress(), department);

        assertNotNull(student.getStudentId());
        assertEquals("John Smith", student.getStudentName());
        assertEquals(Gender.MALE, student.getGender());
        assertEquals(department, student.getDepartment());
        assertTrue(student.getRegisteredCourses().isEmpty());
    }

    /**
     * Tests successful course registration.
     */
    @Test
    void registerCourse_addsCourseToStudentAndCourse() {
        Department department = createDepartment();
        Student student = new Student(
                "John Smith", Gender.MALE, createAddress(), department);
        Course course = new Course("Programming", 3, department);

        assertTrue(student.registerCourse(course));

        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
    }

    /**
     * Tests that duplicate course registration is rejected.
     */
    @Test
    void registerCourse_rejectsDuplicateCourse() {
        Department department = createDepartment();
        Student student = new Student("John Smith", Gender.MALE, createAddress(), department);
        Course course = new Course("Programming", 3, department);

        assertTrue(student.registerCourse(course));
        assertFalse(student.registerCourse(course));

        assertEquals(1, student.getRegisteredCourses().size());
    }

    /**
     * Tests dropping a registered course.
     */
    @Test
    void dropCourse_removesCourseFromBothLists() {
        Department department = createDepartment();
        Student student = new Student("John Smith", Gender.MALE, createAddress(), department);
        Course course = new Course("Programming", 3, department);

        student.registerCourse(course);

        assertTrue(student.dropCourse(course));
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
    }

    /**
     * Tests the simplified student string.
     */
    @Test
    void toSimplifiedString_containsStudentInformation() {
        Department department = createDepartment();
        Student student = new Student("John Smith", Gender.MALE, createAddress(), department);

        String result = student.toSimplifiedString();

        assertTrue(result.contains(student.getStudentId()));
        assertTrue(result.contains("John Smith"));
        assertTrue(result.contains("Computer Science"));
    }
}