package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query("SELECT COUNT(u) > 0 FROM User u WHERE u.username = :username")
    boolean checkUsername(@Param("username") String username);

    boolean existsByUsername(String username);

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);

    List<User> findByIsActive(Boolean isActive);
}