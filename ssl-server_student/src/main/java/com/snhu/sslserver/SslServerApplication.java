package com.snhu.sslserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;




@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

}

// REST Controller that provides /hash endpoint
@RestController

class ServerController {
	// FIXME
	// ***TEMPORARY HMAC KEY, MUST BE REPLACED WITH SECURE RANDOM AND STORED IN A CLOUD VAULT OR ENVIRONMENT VARIABLE BEFORE IMPLEMENTATION***
	private static final String HMACSECRET = "ArtemisDemoKey123!";
	
	/*
	 * Helper function to convert byte array into hex and return a human
	 * readable value using .toString().
	 */
	private String byteToHex(byte[] bytes) {
		
		// Create instance of StringBuilder to append hex values from byte array
		StringBuilder hex = new StringBuilder();
		
		// Enhanced for loop to traverse byte array and format/append to StringBuilder
		for (byte b : bytes) {
			
			// .format ensures 2 characters are always passed with leading zeroes if needed 
			hex.append(String.format("%02x", b));
		}
		
		return hex.toString();
	}
	
	/*
	 * Endpoint function that instantiates HMAC SHA-256 to provide both integrity and
	 * authenticity. Secret key is currently hardcoded and should be generated using SecureRandom
	 * and stored in a secure cloud vault prior to implementation.
	 * 
	 * Returns name, a string, algorithm used, and checksum value.
	 */
	@RequestMapping("/hash")
	public String myHash() {
		
		
		// Try/Catch block to catch NoSuchAlgorith and InvalidKey exceptions
		try {
			
			
			String data = "Hello World Check Sum!";
			
			// Instantiate HMAC SHA-256
			Mac mac = Mac.getInstance("HmacSHA256");
			// Pass in secret key and encode it into bytes using UTF-8
			SecretKeySpec keySpec = new SecretKeySpec(HMACSECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
			
			// Initialize secret key
			mac.init(keySpec);
			// Hash 'data' into a byte array using UTF-8
			final byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
			
			return "<p>Nicholas Kopp</p>" +
				   "<p>Data: " + data + "</p>" +
				   "<p>HMAC (SHA-256): " + byteToHex(hmacBytes) + "</p>";
			
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("Algorithm not found.");
		} catch (InvalidKeyException e) {
			throw new RuntimeException("Invalid Key.");
		}
		
	}
	
}

