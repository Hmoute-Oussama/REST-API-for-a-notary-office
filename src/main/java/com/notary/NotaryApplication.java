package com.notary;

import com.notary.domain.ActeNotarie;
import com.notary.domain.Client;
import com.notary.repository.ActeNotarieRepository;
import com.notary.repository.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NotaryApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotaryApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ClientRepository clientRepository, ActeNotarieRepository acteNotarieRepository) {
		return args -> {

			Client c1 = new Client(null, "Hmoute", "Oussama", "oussamahmoutecrypto@mail.com");
			Client c2 = new Client(null, "Hmoute", "Adam", "adamhmoute@mail.com");
			clientRepository.save(c1);
			clientRepository.save(c2);

			ActeNotarie a1 = new ActeNotarie(null, "Vente", java.time.LocalDateTime.now(), "Vente appartement Paris",
					c1);
			ActeNotarie a2 = new ActeNotarie(null, "Succession", java.time.LocalDateTime.now(),
					"Succession Famille Martin", c2);
			acteNotarieRepository.save(a1);
			acteNotarieRepository.save(a2);
		};
	}
}
