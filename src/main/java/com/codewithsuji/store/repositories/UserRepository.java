package com.codewithsuji.store.repositories;

import com.codewithsuji.store.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User,Long> {

}
