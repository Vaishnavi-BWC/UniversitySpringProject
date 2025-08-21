package com.example.UniversityManagement;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Base64;

@SpringBootApplication
public class UniversityManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(UniversityManagementApplication.class, args);
		byte[] key = Keys.secretKeyFor(SignatureAlgorithm.HS256).getEncoded();
		System.out.println(Base64.getEncoder().encodeToString(key));
	}

}
