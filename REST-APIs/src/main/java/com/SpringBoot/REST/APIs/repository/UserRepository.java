package com.SpringBoot.REST.APIs.repository;

import com.SpringBoot.REST.APIs.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
