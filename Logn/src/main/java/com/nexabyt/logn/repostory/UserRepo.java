package com.nexabyt.logn.repostory;

import org.springframework.stereotype.Repository;

import com.nexabyt.logn.entty.User;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@Repository

	
	public interface UserRepo extends JpaRepository<User, Long> {
	    User findByEmail(String email);
	    List<User> findByRole(String role);
	}



