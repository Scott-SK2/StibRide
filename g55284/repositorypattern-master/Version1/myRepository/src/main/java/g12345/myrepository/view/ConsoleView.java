package g12345.myrepository.view;

import g12345.myrepository.dto.StudentDto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Implementation of a console view.
 *
 * @author jlc
 */
public class ConsoleView implements View {

    /**
     * Prints a text in a console. If you want to indent the text with 2 blank
     * spaces, you just update this method instead of all the display method.
     *
     * @param text text to print in the console.
     */
    static final void print(String text) {
        System.out.println(text);
    }

    @Override
    public void initialize() {
        print("Bienvenue");
    }

    @Override
    public void quit() {
        print("\nBye Bye\n");
    }

    @Override
    public void displayError(String message) {
        print("\nErreur : " + message);
    }

    @Override
    public void displayAll(List<StudentDto> dtos) {
        print("======== STUDENTS ===========");
        print("Time :\t" + LocalDateTime.now());
        print("Count :\t" + dtos.size());
        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < dtos.size(); index++) {
            StudentDto current = dtos.get(index);
            builder.append("|| ");
            builder.append(index + 1);
            builder.append('\t');
            builder.append(current.getMatricule());
            builder.append('\t');
            builder.append(current.getFirstName());
            builder.append('\t');
            builder.append(current.getLastName());
            builder.append("\t||\n");
        }
        print(builder.toString());
    }

    @Override
    public void displayExist(String message, int key, boolean exist) {
        if (exist) {
            print(message + key
                    + " est présent dans le repository");
        } else {
            print(message + key
                    + " est absent du repository");
        }
        print("");
    }

    @Override
    public void displayStudent(StudentDto student) {
        print("Lecture du repository : "
                + student.getMatricule()
                + " " + student.getFirstName()
                + " " + student.getLastName());
    }

    @Override
    public void displayStep(String message) {
        print(message);
    }

}
