package in.scalive.runner;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import in.scalive.model.User;
import in.scalive.service.UserService;



@Component
public class MyCommandlineRunner implements CommandLineRunner {

	@Autowired
	private UserService serv;

	@Override
	public void run(String... args) throws Exception {
		
//		System.out.println(serv.findByName("Manu"));
//		System.out.println(serv.findByName("Phool"));
		
//		List<User> list = serv.findByNameOrEmail("Manu", "bittu@gmail.com");
//		for(User user : list) {
//			System.out.println(user);
//		}
		
//		List<User> list = serv.findBySalGreaterThan(30000.0);
//		for(User user : list) {
//			System.out.println(user);
//		}
		
	
		System.out.println("Count : "+ serv.findByEmailNull());
		
		
		
//		List<User> list = serv.findByNameStartingWith("a");
//		for(User user : list) {
//			System.out.println(user);
//		}
 	}

}
