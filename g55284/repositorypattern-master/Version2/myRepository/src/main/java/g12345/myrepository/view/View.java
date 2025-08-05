package g12345.myrepository.view;

import g12345.myrepository.dto.StudentDto;
import java.util.List;

/**
 * Generic view.
 *
 * @author jlc
 */
public interface View {

    /**
     * Displays all the students.
     *
     * @param dtos students to display.
     */
    void displayAll(List<StudentDto> dtos);

    /**
     * Displays an error message.
     *
     * @param message the error message.
     */
    void displayError(String message);

    /**
     * Displays if a student exist in the repository.
     *
     * @param message message to display.
     * @param key key of the student to search.
     * @param exist true if the student is in the repository.
     */
    void displayExist(String message, int key, boolean exist);

    /**
     * Displays the current step of the application.
     *
     * @param message title of the step (REPOSITORY ADD, REPOSITORY UPDATE,...).
     */
    void displayStep(String message);

    /**
     * Displays a student.
     *
     * @param student student to display.
     */
    void displayStudent(StudentDto student);

    /**
     * Prints a welcome message.
     */
    void initialize();

    /**
     * Prints a farewell message.
     */
    void quit();

}
