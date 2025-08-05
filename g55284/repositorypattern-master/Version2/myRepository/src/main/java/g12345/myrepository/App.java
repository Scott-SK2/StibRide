package g12345.myrepository;

import g12345.myrepository.config.ConfigManager;
import g12345.myrepository.dto.StudentDto;
import g12345.myrepository.exception.RepositoryException;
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
            boolean exist = repository.contains(BOB.getKey());
            view.displayExist("Avant ajout : ", BOB.getKey(), exist);
            repository.add(BOB);
            exist = repository.contains(BOB.getKey());
            view.displayExist("Après ajout : ", BOB.getKey(), exist);

            StudentDto refresh = repository.get(KEY);
            view.displayStudent(refresh);

            view.displayStep("\n======== REPOSITORY UPDATE ===========");
            StudentDto updateStudent = new StudentDto(12345, "Star", "Patrick");
            exist = repository.contains(KEY);
            view.displayExist("Avant update : ", KEY, exist);
            repository.add(updateStudent);
            refresh = repository.get(KEY);
            view.displayStudent(refresh);
            dtos = repository.getAll();
            view.displayAll(dtos);

            view.displayStep("\n======== REPOSITORY REMOVE ===========");
            exist = repository.contains(KEY);
            view.displayExist("Avant remove : ", KEY, exist);
            repository.remove(KEY);
            exist = repository.contains(KEY);
            view.displayExist("Après remove : ", KEY, exist);
            dtos = repository.getAll();
            view.displayAll(dtos);
        } catch (IOException | RepositoryException ex) {
            Logger.getLogger(App.class.getName()).log(Level.SEVERE, null, ex);
            System.exit(-1);
        }

    }

    private App() {

    }
}
