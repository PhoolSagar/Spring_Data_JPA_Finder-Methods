package in.scalive.runner;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.scalive.model.User;
import in.scalive.model.UserNameAndEmail;
import in.scalive.service.UserService;



@Component
public class MyCommandlineRunner implements CommandLineRunner {

	@Autowired
	private UserService serv;

	@Override
	public void run(String... args) throws Exception {
		
		UserNameAndEmail obj = serv.getById(101);
		
		
		System.out.println("Name : "+ obj.getName());
		System.out.println("Email : "+ obj.getEmail());
 	}

}
