package be.icc.bxl.reservations.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import be.icc.bxl.reservations.model.User;

public interface UserRepository
        extends CrudRepository<User, Long> {

    User findByLogin(String login);

    List<User> findByLastname(String lastname);

    User findById(long id);
}
