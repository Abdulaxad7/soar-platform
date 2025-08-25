package com.example.repository;

import com.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername(String username);

    boolean existsUserByEmail(String email);


    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE users
            SET first_name = CASE
                WHEN CAST(:firstName AS varchar) IS NOT NULL THEN CAST(:firstName AS varchar)
                ELSE first_name
            END,
            last_name = CASE
                WHEN CAST(:lastName AS varchar) IS NOT NULL THEN CAST(:lastName AS varchar)
                ELSE last_name
            END
            WHERE username = :username
            """, nativeQuery = true)
    Integer updateUserPersonalInfo(@Param("firstName") String firstName, @Param("lastName") String lastName, @Param("username") String username);
}
