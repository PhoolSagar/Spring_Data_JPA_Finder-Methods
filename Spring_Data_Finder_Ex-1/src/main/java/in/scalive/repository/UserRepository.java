package in.scalive.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import in.scalive.model.User;

public interface UserRepository extends CrudRepository<User, Integer>{
	
	// Find by name
	User findByName(String name);
	
	// find by attribute 'Or' condition
	List<User> findByNameOrEmail(String name, String email);
	
	// find by attribute 'GreaterThan' condition
	List<User> findBySalGreaterThan(Double sal);
	
	// Count which contain null in email 
	long countByEmailIsNull();
	
	// find with attribute 'starting with'
	List<User> findByNameStartingWith(String name);

}
