package in.scalive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import in.scalive.model.User;
import in.scalive.model.UserNameAndEmail;

public interface UserRepository extends CrudRepository<User, Integer>{
	
	@Query("Select u.name as name, u.email as email from User u where id = ?1")
	UserNameAndEmail getById(Integer id);
	
	
	
}
