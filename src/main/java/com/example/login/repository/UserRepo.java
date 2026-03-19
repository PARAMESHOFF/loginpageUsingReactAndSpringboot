package com.example.login.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.login.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User,Integer>{
	User findByUsername(String name);

}
