package com.wipro.marriagehallbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.marriagehallbooking.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
