
package com.karthikPratice.studentManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karthikPratice.studentManagement.model.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {

    boolean existsByUserName(String userName);

    Optional<Users> findByUserName(String userName);
}
