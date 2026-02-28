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
		

		vetementService.saveVetement(new Vetement("Pantalon", 55.0, "pantalon456@fashionstore.tn", new Date(), 2L));
		vetementService.saveVetement(new Vetement("Manteau", 120.0, "manteau303@styleplus.tn", new Date(), 6L));
		vetementService.saveVetement(new Vetement("Short", 35.0, "short404@shopmode.tn", new Date(), 7L));
	}
}