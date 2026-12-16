import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode


public class Department {

    private String departmentId;
    private String departmentName;

    private static int nextId = 1;

    /**
     * Checks department name contains only letters and spaces.
     *
     * @param departmentName the department to validate
     * @return true if the name contains only letters and spaces, false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {

        if (departmentName == null || departmentName.trim().isEmpty()) {
            return false;
        }

        return departmentName.matches("[a-zA-Z ]+");
    }

    /**
     * Constructs a Department using its name
     * If the name is valid, an automatically generated department ID
     * is assigned. Otherwise, the department fields are set to null.
     *
     * @param departmentName the name of the department
     */
    public Department(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId++);
            this.departmentName = util.Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Sets the department name if it contains only letters and spaces.
     * The name is converted to title case when valid.
     *
     * @param departmentName the new department name
     */
    public void setDepartmentName(String departmentName) {

        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = util.Util.toTitleCase(departmentName);
        } else {
            this.departmentName = null;
        }
    }
}





