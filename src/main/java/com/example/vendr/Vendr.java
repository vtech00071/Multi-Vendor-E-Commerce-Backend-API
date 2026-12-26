package com.example.vendr;

import io.jsonwebtoken.Jwts;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.crypto.SecretKey;
import java.util.Base64;

@SpringBootApplication
public class Vendr {

	public static void main(String[] args) {
		//generate the security key
		SecretKey secretKey = Jwts.SIG.HS256.key().build();
		//ENCODE THE SECURITY KEY
		String key = Base64.getEncoder().encodeToString(secretKey.getEncoded());
		System.out.println(key);
		SpringApplication.run(Vendr.class, args);

	}

}
