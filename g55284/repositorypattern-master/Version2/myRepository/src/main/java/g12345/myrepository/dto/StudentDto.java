package g12345.myrepository.dto;

/**
 * Data transfer object of a student. The key of the student is an integer, its
 * id.
 *
 * @author jlc
 */
public class StudentDto extends Dto<Integer> {

    private String lastName;
    private String firstName;

    /**
     * Creates a new instance of <code>StudentDto</code>.
     *
     * @param number id of the student.
     * @param lastName lastname of the student.
     * @param firstName firstname of the student.
     */
    public StudentDto(int number, String lastName, String firstName) {
        super(number);
        this.lastName = lastName;
        this.firstName = firstName;
    }

    /**
     * Returns the lastName of the student.
     *
     * @return the lastName of the student.
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets the lastname of a student.
     *
     * @param lastName lastname of the student.
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the firstName of the student.
     *
     * @return the firstName of the student.
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets the firstName of a student.
     *
     * @param firstName firstname of the student.
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    @Override
    public String toString() {
        return "StudentDTO{" + "number=" + key + ", lastName=" + lastName + ", firstName=" + firstName + '}';
    }

}
