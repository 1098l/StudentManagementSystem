
import enums.Gender;
import enums.Province;

public class Main {

    public static void main(String[] args) {

        // create a department
        Department department = new Department("Computer Science");

        // create student addresses
        Address address1 = new Address(123, "Main Street", "Montreal", Province.QC, "H2X1Y4");

        Address address2 = new Address(456, "University Avenue", "Montreal", Province.QC, "H3A2B4");

        // create students
        Student student1 = new Student("John Smith", Gender.MALE, address1, department);

        Student student2 = new Student("Sarah Johnson", Gender.FEMALE, address2, department);

        // create a course
        Course course = new Course("Introduction to Java", 3.0, department);

        // add assignments (weights total 100%)
        course.addAssignment("Midterm", 40);
        course.addAssignment("Final Project", 60);

        // register students
        student1.registerCourse(course);
        student2.registerCourse(course);

        // display student information
        System.out.println("========== STUDENTS ==========");
        System.out.println(student1);
        System.out.println();
        System.out.println(student2);

        // display course information
        System.out.println("\n========== COURSE ==========");
        System.out.println(course);

        // generate scores and display results
        course.generateScores();

        System.out.println("\n========== COURSE RESULTS ==========");
        course.displayScores();

    }
}
