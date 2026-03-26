package za.ac.cput.repository;
/* IRepository.java
 * Generic repository interface
 * Author: Rose Molakeng (231173164)
 * Date: 23 March 2026
 */


import java.util.List;
import java.util.Optional;

/**
 * Generic Repository interface for CRUD operations
 *
 * @param <T>  The entity type
 * @param <ID> The ID type (usually Long)
 */
public interface IRepository<T, ID> {
    T create(T entity);

    Optional<T> read(ID id);

    T update(T entity);

    boolean delete(ID id);

    List<T> getAll();
}