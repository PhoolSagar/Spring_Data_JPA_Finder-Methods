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
	
	public User findByName(String name) {
		return repo.findByName(name);
	}
	
	public List<User> findByNameOrEmail(String name, String email){
		return repo.findByNameOrEmail(name, email);
	}
	
	
	
	public long findByEmailNull(){
		return repo.countByEmailIsNull();
	}
	
	
	public List<User> findBySalGreaterThan(Double sal){
		return repo.findBySalGreaterThan(sal);
	}
	
	public List<User> findByNameStartingWith(String name){
		return repo.findByNameStartingWith(name);
	}
	
	


}
