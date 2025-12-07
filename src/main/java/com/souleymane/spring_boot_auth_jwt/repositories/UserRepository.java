package com.souleymane.spring_boot_auth_jwt.repositories;

import com.souleymane.spring_boot_auth_jwt.models.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {
    Optional<User> findByEmail(String email);

}
