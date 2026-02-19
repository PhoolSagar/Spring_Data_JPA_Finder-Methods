package in.scalive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.scalive.model.User;

public interface UserRepository extends CrudRepository<User, Integer>{
	
	@Query("Select u from User u where u.email = ?1" )
	User showByEmail(String email);
	
	@Query("Select u from User u where u.email = :email" )
	User getByEmail(String email);
	
	
}
