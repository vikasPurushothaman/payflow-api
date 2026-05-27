package com.payflow.payflow_api.repository;

import com.payflow.payflow_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    @Query("SELECT u FROM User u WHERE u.upi_id = ?1")
    Optional<User> findByUpiId(String upiId);


}
