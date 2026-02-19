package in.scalive.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import in.scalive.model.User;

public interface UserRepository extends CrudRepository<User, Integer>{
	
	@Modifying
	@Transactional
	@Query("update User u set u.sal = :sal, u.name = :name, u.email = :email where u.id =:id")
	int updateById(Double sal, String name, String email,Integer id);
	
	
	
}
