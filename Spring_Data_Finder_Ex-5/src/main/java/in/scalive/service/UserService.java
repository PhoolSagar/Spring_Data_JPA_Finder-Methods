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
	
	public int updateById(Double sal, String name, String email,Integer id) {
		return repo.updateById(sal, name, email, id);
	}
	
	
	


}
