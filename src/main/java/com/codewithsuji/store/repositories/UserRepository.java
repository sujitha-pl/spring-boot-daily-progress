package com.codewithsuji.store.repositories;

import com.codewithsuji.store.dtos.UserSummary;
import com.codewithsuji.store.entities.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User,Long> {
    @EntityGraph(attributePaths = {"tags","addresses"}) //Fetch User + Tags together in ONE query ✅ Bring tags along with user now
    Optional<User> findByEmail(String email);

    @EntityGraph(attributePaths = "addresses")
    @Query("select u from User u")
   List<User> findAllWithAddresses();

    @EntityGraph(attributePaths = "profile")
    @Query("select u.id as id, u.email as email from User u where u.profile.loyaltyPoints > :val order by u.email")
    List<UserSummary> findLoyalUsers(@Param("val") Integer val);
}
