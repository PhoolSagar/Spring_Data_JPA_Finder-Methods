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
		
		int obj = serv.updateById(60000.0, "Phoolsagar", "phoolsagar@gmail.com", 101);
		
		
	System.out.println(obj);
 	}

}
