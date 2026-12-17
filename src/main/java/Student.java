import java.util.ArrayList;
import java.util.List;
import enums.Gender;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * represents a student enrolled in the student management system
 * Each student has a unique ID, information and adress, a department and courses
 */
@Getter
@Setter
@EqualsAndHashCode
public class Student {

    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    /**
     * constructs a cudent with the specific information
     * generates id
     *
     * @param studentName the student's name
     * @param gender the student's gender
     * @param address the student's address
     * @param department the student's department
     */
    public Student(String studentName, Gender gender, Address address, Department department) {

        this.studentId = String.format("S%05d", nextId++);
        this.studentName = util.Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * registers the student in a course. the student is added to the course's registered student list,
     * and a null score is added for the student to each assignment
     *
     * @param course the course to register in
     * @return true if registration succeeds, false if already registered or if the course is null
     */
    public boolean registerCourse(Course course) {

        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.addStudentFromStudent(this);

        return true;
    }

    /**
     * removes the student from a registered course.
     *
     * @param course the course to drop
     * @return true if the course was successfully dropped, false otherwise
     */
    public boolean dropCourse(Course course) {

        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.removeStudentFromStudent(this);

        return true;
    }

    /**
     * returns a simplified representation of the student
     *
     * @return a string containing the student ID, name, and department name
     */
    public String toSimplifiedString() {

        return studentId + ", " + studentName + ", " + (department == null ? null : department.getDepartmentName());
    }

    /**
     * returns a string representation of the student and their registered courses.
     *
     * @return a formatted string containing the student's information
     */
    @Override
    public String toString() {

        String result = "Student ID: " + studentId
                + ", Name: " + studentName
                + ", Gender: " + gender
                + ", Address: " + address
                + ", Department: " + department
                + "\nRegistered Courses: ";

        for (Course course : registeredCourses) {
            result += "\n" + course.toSimplifiedString();
        }

        return result;
    }

    /**
     * adds a course to the student's registered course list.
     * when a course registers a student
     *
     * @param course the course to add
     */
    void addCourseFromCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            registeredCourses.add(course);
        }
    }

    /**
     * removes a course from the student's registered course list
     * for student is removed from the course
     *
     * @param course the course to remove
     */
    void removeCourseFromCourse(Course course) {
        registeredCourses.remove(course);
    }
}
