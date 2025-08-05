package g12345.myrepository.repository;

import g12345.myrepository.dto.StudentDto;
import g12345.myrepository.exception.RepositoryException;
import g12345.myrepository.file.StudentDao;
import java.util.List;

/**
 * Repository of the students This repository can add, remove, search any
 * student.
 *
 * @author jlc
 */
public class StudentRepository implements Repository<Integer, StudentDto> {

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
    public void add(StudentDto item) throws RepositoryException {
        if (contains(item.getKey())) {
            dao.update(item);
        } else {
            dao.insert(item);
        }
    }

    @Override
    public void remove(Integer key) throws RepositoryException {
        dao.delete(key);
    }

    @Override
    public List<StudentDto> getAll() throws RepositoryException {
        return dao.selectAll();
    }

    @Override
    public StudentDto get(Integer key) throws RepositoryException {
        return dao.select(key);
    }

    @Override
    public boolean contains(Integer key) throws RepositoryException {
        StudentDto refreshItem = dao.select(key);
        return refreshItem != null;
    }

}
