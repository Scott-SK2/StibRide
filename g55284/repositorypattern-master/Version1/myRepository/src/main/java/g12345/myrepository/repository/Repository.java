package g12345.myrepository.repository;

import java.io.IOException;
import java.util.List;

/**
 * Repository pattern to manage a resource of the application: a file, a
 * database, a web service.
 *
 * @param <T> an element.
 * @author jlc
 */
public interface Repository<T> {

    /**
     * Add an element to the repository. If the element exists, the repository
     * updates this element.
     *
     * @param item the element to add.
     * @throws IOException if the repository can't access to the element.
     */
    void add(T item) throws IOException;

    /**
     * Removes the element of the specific key.
     *
     * @param item the element to removes.
     * @throws IOException if the repository can't access to the element.
     */
    void remove(T item) throws IOException;

    /**
     * Returns all the elements of the repository.
     *
     * @return all the elements of the repository.
     * @throws IOException if the repository can't access to the elements.
     */
    List<T> getAll() throws IOException;

    /**
     * Return the element of the repository with the specific key.
     *
     * @param item the element.
     * @return the element of the repository with the specific key.
     * @throws IOException if the repository can't access to the element.
     */
    T get(T item) throws IOException;

    /**
     * Returns true if the element exist in the repository and false otherwise.
     * An element is found by this key.
     *
     * @param the element.
     * @return true if the element exist in the repository and false otherwise.
     * @throws IOException if the repository can't access to the element.
     */
    boolean contains(T item) throws IOException;

}
