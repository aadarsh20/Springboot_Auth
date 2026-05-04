package com.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.model.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer>{

	Users findByUsername(String username);

}
