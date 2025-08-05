package g12345.myrepository.repository;

import java.io.IOException;
import java.util.List;

/**
 * Data access object of a resource (file, database, web service).
 *
 * @param <T> item of the resource.
 * @author jlc
 * @see <a href="https://en.wikipedia.org/wiki/Data_access_object"> Wikipedia</a>
 */
public interface Dao<T> {

    /**
     * Inserts an element into the resource.
     *
     * @param item item to insert.
     * @throws IOException if the resource can't be accessed.
     */
    void insert(T item) throws IOException;

    /**
     * Deletes the item of the specific key from the resource.
     *
     * @param item the element to delete.
     * @throws IOException if the resource can't be accessed.
     */
    void delete(T item) throws IOException;

    /**
     * Update an element of the resource. The search of the element is based on
     * its key.
     *
     * @param item item to update.
     * @throws IOException if the resource can't be accessed.
     */
    void update(T item) throws IOException;

    /**
     * Returns all the elements of the resource. This method can be long.
     *
     * @return all the elements of the resource.
     * @throws IOException if the resource can't be accessed.
     */
    List<T> selectAll() throws IOException;

    /**
     * Returns an element based on its key.
     *
     * @param item the element to select.
     * @return an element based on its key.
     * @throws IOException if the resource can't be accessed.
     */
    T select(T item) throws IOException;
}
