package g12345.myrepository.dto;

/**
 * Data transfer object of a student. The key of the student is an integer, its
 * id.
 *
 * @author jlc
 */
public class StudentDto {

    private int matricule;
    private String lastName;
    private String firstName;

    /**
     * Creates a new instance of <code>StudentDto</code>.
     *
     * @param matricule id of the student.
     * @param lastName  lastname of the student.
     * @param firstName firstname of the student.
     */
    public StudentDto(int matricule, String lastName, String firstName) {
        this.matricule = matricule;
        this.lastName = lastName;
        this.firstName = firstName;
    }

    /**
     * Returns the matricule (number) of the student.
     *
     * @return the matricule of the student.
     */
    public int getMatricule() {
        return matricule;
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
        return "StudentDTO{" + "matricule=" + matricule + ", lastName=" + lastName + ", firstName=" + firstName + '}';
    }

}
