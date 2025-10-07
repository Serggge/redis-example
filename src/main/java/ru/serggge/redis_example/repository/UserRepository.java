package ru.serggge.redis_example.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.serggge.redis_example.entity.User;

@Repository
public interface UserRepository extends CrudRepository<User, String> {
}
