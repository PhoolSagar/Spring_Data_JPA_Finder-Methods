package in.scalive.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.model.User;
import in.scalive.repository.UserRepository;

@Service
public class UserService {

	private UserRepository repo;

	@Autowired
	public UserService(UserRepository repo) {
		this.repo = repo;
	}
	
	public User showByEmail(String email) {
		return repo.showByEmail(email);
	}
	
	public User getByEmail(String email) {
		return repo.getByEmail(email);
	}
	
	


}
