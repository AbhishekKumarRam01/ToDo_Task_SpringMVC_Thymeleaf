package com.abhi.it.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abhi.it.entity.UserRegistration;
@Repository
public interface  UserRegistrationRepo extends JpaRepository<UserRegistration,Integer> {
	public UserRegistration findByEmailAndPassword(String email,String password);

}
