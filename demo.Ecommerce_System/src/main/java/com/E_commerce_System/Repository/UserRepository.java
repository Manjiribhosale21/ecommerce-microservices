package com.E_commerce_System.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.E_commerce_System.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	Optional<User> findByUsername(String username);

}
