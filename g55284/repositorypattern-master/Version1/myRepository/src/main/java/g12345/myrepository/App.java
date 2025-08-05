package g12345.myrepository;

import g12345.myrepository.config.ConfigManager;
import g12345.myrepository.dto.StudentDto;
import g12345.myrepository.repository.StudentRepository;
import g12345.myrepository.view.ConsoleView;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * <code> myRepository </code> is a test application to understand the
 * repository pattern in a generic implementation.
 *
 * @author jlc
 */
public class App {

    private static final int KEY = 12_345;
    private static final StudentDto BOB
            = new StudentDto(KEY, "SquarePants", "SpongeBob");

    private App() {

    }

    /**
     * Entry points to the <code> myRepository </code> application.
     *
     * @param args no arguments needed.
     */
    public static void main(String[] args) {
        try {
            ConfigManager.getInstance().load();

            ConsoleView view = new ConsoleView();

            StudentRepository repository = new StudentRepository();

            List<StudentDto> dtos = repository.getAll();
            view.displayAll(dtos);

            view.displayStep("\n======== REPOSITORY ADD ===========");
            boolean exist = repository.contains(BOB);
            view.displayExist("Avant ajout : ", BOB.getMatricule(), exist);
            repository.add(BOB);
            exist = repository.contains(BOB);
            view.displayExist("Après ajout : ", BOB.getMatricule(), exist);

            StudentDto refresh = repository.get(BOB);
            view.displayStudent(refresh);

            view.displayStep("\n======== REPOSITORY UPDATE ===========");
            StudentDto updateStudent = new StudentDto(12345, "Star", "Patrick");
            exist = repository.contains(updateStudent);
            view.displayExist("Avant update : ", KEY, exist);
            repository.add(updateStudent);
            refresh = repository.get(updateStudent);
            view.displayStudent(refresh);
            dtos = repository.getAll();
            view.displayAll(dtos);

            view.displayStep("\n======== REPOSITORY REMOVE ===========");
            exist = repository.contains(updateStudent);
            view.displayExist("Avant remove : ", KEY, exist);
            repository.remove(updateStudent);
            exist = repository.contains(updateStudent);
            view.displayExist("Après remove : ", KEY, exist);
            dtos = repository.getAll();
            view.displayAll(dtos);
        } catch (IOException ex) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, null, ex);
            System.exit(-1);
        }

    }
}
