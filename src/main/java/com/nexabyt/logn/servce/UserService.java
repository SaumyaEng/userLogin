package com.nexabyt.logn.servce;


	import org.springframework.stereotype.Service;

import com.nexabyt.logn.entty.User;
import com.nexabyt.logn.repostory.UserRepo;

import java.util.List;

	@Service
	public class UserService {

	    private final UserRepo repo;

	    public UserService(UserRepo repo) {
	        this.repo = repo;
	    }

	    public User registerUser(User user) {
	        return repo.save(user);
	    }

	    public User login(String email, String password) {
	        User u = repo.findByEmail(email);
	        if (u != null && u.getPassword().equals(password)) {
	            return u;
	        }
	        return null;
	    }

	    public List<User> getAllMerchants() {
	        return repo.findByRole("MERCHANT");
	    }

	    public void changeStatus(Long id, boolean status) {
	        User u = repo.findById(id).orElseThrow();
	        u.setActive(status);
	        repo.save(u);
	    }
	}


