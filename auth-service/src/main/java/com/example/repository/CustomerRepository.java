package com.example.repository;

import com.example.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    Customer findCustomerByUser_Username(String username);


    @Modifying(clearAutomatically = true)
    @Query(value = """
            UPDATE customers
            SET phone_number = CASE
                    WHEN CAST(:phoneNumber AS varchar) IS NOT NULL THEN CAST(:phoneNumber AS varchar)
                    ELSE phone_number
                END,
                address = CASE
                    WHEN CAST(:address AS varchar) IS NOT NULL THEN CAST(:address AS varchar)
                    ELSE address
                END,
                date_of_birth = CASE
                    WHEN CAST(:dateOfBirth AS date) IS NOT NULL THEN CAST(:dateOfBirth AS date)
                    ELSE date_of_birth
                END
            WHERE user_id IN (
                SELECT id
                FROM users
                WHERE username = :username
            )
            """, nativeQuery = true)
    Integer updateCustomerInfo(@Param("phoneNumber") String phoneNumber,
                               @Param("address") String address,
                               @Param("dateOfBirth") LocalDate dateOfBirth,
                               @Param("username") String username);

    boolean existsCustomerByUser_Username(String username);
}