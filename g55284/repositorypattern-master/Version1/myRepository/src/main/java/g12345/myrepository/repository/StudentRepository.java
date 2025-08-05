package g12345.myrepository.repository;

import g12345.myrepository.dto.StudentDto;
import g12345.myrepository.file.StudentDao;

import java.io.IOException;
import java.util.List;

/**
 * Repository of the students This repository can add, remove, search any
 * student.
 *
 * @author jlc
 */
public class StudentRepository implements Repository<StudentDto> {

    private final StudentDao dao;

    /**
     * Creates a new instance of <code>StudentRepository</code> with a
     * compatible <code>StudentDao</code>.
     */
    public StudentRepository() {
        dao = StudentDao.getInstance();
    }

    /**
     * Creates a new instance of <code>StudentRepository</code>. The compatible
     * <code>StudentDao</code> has to be given. Useful for the unit test.
     *
     * @param dao compatible <code>StudentDao</code>.
     */
    StudentRepository(StudentDao dao) {
        this.dao = dao;
    }

    @Override
    public void add(StudentDto item) throws IOException {
        if (contains(item)) {
            dao.update(item);
        } else {
            dao.insert(item);
        }
    }

    @Override
    public void remove(StudentDto item) throws IOException {
        if (contains(item)) {
            dao.delete(item);
        }
        //dao.delete(item);
    }

    @Override
    public List<StudentDto> getAll() throws IOException {
        return dao.selectAll();
    }

    @Override
    public StudentDto get(StudentDto item) throws IOException {
        return dao.select(item);
    }

    @Override
    public boolean contains(StudentDto item) throws IOException {
        StudentDto refreshItem = dao.select(item);
        return refreshItem != null;
    }

}
