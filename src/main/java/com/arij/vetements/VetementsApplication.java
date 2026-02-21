package com.arij.vetements;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.arij.vetements.entities.Vetement;
import com.arij.vetements.service.VetementService;

@SpringBootApplication
public class VetementsApplication implements CommandLineRunner{

	@Autowired
	VetementService vetementService;

		
	public static void main(String[] args) {
		SpringApplication.run(VetementsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		vetementService.saveVetement(new Vetement("Robe d'été", 60.0, "robe.shop@gmail.com", new Date()));
		vetementService.saveVetement(new Vetement("Veste en cuir", 120.0, "veste.shop@gmail.com", new Date()));
		vetementService.saveVetement(new Vetement("Chapeau de soleil", 20.0, "chapeau.shop@gmail.com", new Date()));
	}

}
