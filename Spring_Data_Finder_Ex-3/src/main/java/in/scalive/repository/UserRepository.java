package in.scalive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.scalive.model.User;

public interface UserRepository extends CrudRepository<User, Integer>{
	
	@Query(value = "Select * from users where email = ?1", nativeQuery = true)
	User showByEmail(String email);
	
	
	
	
}
