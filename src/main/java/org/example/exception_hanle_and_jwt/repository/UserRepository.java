package org.example.exception_hanle_and_jwt.repository;

import org.example.exception_hanle_and_jwt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
