import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Department class
 */
class DepartmentTest {

    /**
     * Tests department name validation.
     */
    @Test
    void isDepartmentNameValid_checksNames() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertTrue(Department.isDepartmentNameValid("Mathematics"));
        assertFalse(Department.isDepartmentNameValid("Science123"));
        assertFalse(Department.isDepartmentNameValid(""));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    /**
     * Tests construction of a valid department.
     */
    @Test
    void constructor_validName_createsDepartment() {
        Department department = new Department("computer science");

        assertNotNull(department.getDepartmentId());
        assertEquals("Computer Science", department.getDepartmentName());
    }

    /**
     * Tests construction with an invalid department name.
     */
    @Test
    void constructor_invalidName_setsFieldsToNull() {
        Department department = new Department("Science123");

        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }

    /**
     * Tests department name setter and string representation.
     */
    @Test
    void setDepartmentNameAndToString_workCorrectly() {
        Department department = new Department("Science");

        department.setDepartmentName("computer science");

        assertEquals("Computer Science", department.getDepartmentName());
        assertTrue(department.toString().contains("Computer Science"));

        department.setDepartmentName("Science123");
        assertNull(department.getDepartmentName());
    }
}