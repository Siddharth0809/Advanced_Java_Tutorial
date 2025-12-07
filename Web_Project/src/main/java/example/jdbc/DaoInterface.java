package example.jdbc;

import java.util.Collection;

public interface DaoInterface<T, ID> {

    Collection<T> getAll();
    T getOne(ID id);
    void create(T obj);
    void update(T t);
	void delete(Integer id);
}
