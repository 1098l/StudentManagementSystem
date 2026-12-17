
import java.util.ArrayList;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a course offered by an academic department.
 *
 * A course contains assignments, students, and scores
 * methods for managing registrations, calculating averages, generating student scores
 */
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Course {

    @EqualsAndHashCode.Include
    private String courseId;

    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    private static int nextId = 1;

    /**
     * constructs a course with the specified name, credits, department.
     * a unique course ID is generated automatically.
     *
     * @param courseName the name of the course
     * @param credits the number of credits assigned to the course
     * @param department the department offering the course
     */
    public Course(String courseName, double credits, Department department) {

        this.courseId = String.format("C-%s-%02d",
                department.getDepartmentId(), nextId++);

        this.courseName = util.Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    /**
     * checks whether the total weight of all assignments equals 100%.
     *
     * @return true if the assignment weights total 100%, false otherwise
     */
    public boolean isAssignmentWeightValid() {

        double totalWeight = 0;

        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }

        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    /**
     * registers a student in this course.
     *
     * @param student the student to register
     * @return true if registration succeeds, false if already registered or the student is null
     */
    public boolean registerStudent(Student student) {

        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);
        student.addCourseFromCourse(this);

        return true;
    }

    /**
     * adds a student to the course when registration is initiated from the Student class.
     *
     * This helper method avoids calling registerStudent again
     * and creating an infinite loop.
     *
     * @param student the student to add
     */
    void addStudentFromStudent(Student student) {

        if (!registeredStudents.contains(student)) {

            registeredStudents.add(student);

            for (Assignment assignment : assignments) {
                assignment.getScores().add(null);
            }

            finalScores.add(null);
        }
    }

    /**
     * Removes a student from the course when dropping the course, is initiated from the Student class.
     * The students corresponding score entries are removed
     *
     * @param student the student to remove
     */
    void removeStudentFromStudent(Student student) {

        int studentIndex = registeredStudents.indexOf(student);

        if (studentIndex != -1) {

            registeredStudents.remove(studentIndex);

            for (Assignment assignment : assignments) {
                assignment.getScores().remove(studentIndex);
            }

            finalScores.remove(studentIndex);
        }
    }

    /**
     * calculates the weighted average for every registered student.
     *
     * returned array follows the same order as the registered students
     *
     * @return an array containing each student's weighted average
     */
    public int[] calcStudentsAverage() {

        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {

            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100.0;
                }
            }
            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * creates and adds a new assignment to the course.
     *
     * a null score placeholder is added for every currently registered student.
     *
     * @param assignmentName the name of the new assignment
     * @param weight the percentage weight of the assignment
     * @return true after the assignment is added
     */
    public boolean addAssignment(String assignmentName, double weight) {

        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * generates scores for all assignments and calculates the final
     * weighted average for every registered student.
     */
    public void generateScores() {

        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();
        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * displays a table containing student scores and assignment averages,
     * and each student's final weighted average.
     */
    public void displayScores() {

        System.out.println("Course: " + courseName);
        System.out.println();
        System.out.printf("%-20s", "Student");

        for (Assignment assignment : assignments) {
            System.out.printf("%-15s", assignment.getAssignmentName());
        }
        System.out.printf("%-15s%n", "Final Average");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s",
                    registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {

                Integer score = assignment.getScores().get(i);

                System.out.printf("%-15s",
                        score == null ? "N/A" : score);
            }

            Integer finalScore = finalScores.get(i);

            System.out.printf("%-15s%n",
                    finalScore == null ? "N/A" : finalScore);
        }

        System.out.printf("%-20s", "Assignment Average");

        for (Assignment assignment : assignments) {

            System.out.printf("%-15.2f",
                    assignment.calcAssignmentAvg());
        }

        System.out.println();
    }

    /**
     * returns a simplified representation of the course.
     *
     * @return a string containing the course ID, name, credits, department.
     *
     */
    public String toSimplifiedString() {

        return courseId + ", "
                + courseName + ", "
                + credits + ", "
                + department.getDepartmentName();
    }

    /**
     * returns a detailed string representation of the course (assignment information and registration)
     *
     * @return a formatted string representing the course
     */
    @Override
    public String toString() {

        String result = "Course ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nCredits: " + credits
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments: " + assignments
                + "\nRegistered Students:";

        for (Student student : registeredStudents) {
            result += "\n" + student.toSimplifiedString();
        }

        result += "\nAssignment Weights Valid: " + isAssignmentWeightValid();

        return result;
    }
}
