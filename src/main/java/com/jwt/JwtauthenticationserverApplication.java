package com.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.jwt.model.User;
import com.jwt.repo.UserRepository;

@SpringBootApplication
public class JwtauthenticationserverApplication implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(JwtauthenticationserverApplication.class, args);
	}

	public void createUser() {
		try {
			User user = new User();
			user.setUsername("testuser");
			user.setPassword("testpassword");
			user.setEmail("testuser@gmail.com");
			user.setRole("Admin");
			user.setEnabled(true);
			userRepository.save(user);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run(String... args) throws Exception {
		createUser();
	}

}
