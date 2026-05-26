package net.javaG.banking_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Tells spring that this is the "main project" to start everything
@SpringBootApplication
public class BankingAppApplication {

	// starts the entire backend server
	public static void main(String[] args) {
		SpringApplication.run(BankingAppApplication.class, args);
	}

}
