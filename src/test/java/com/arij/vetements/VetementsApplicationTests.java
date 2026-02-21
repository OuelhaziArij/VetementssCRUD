package com.arij.vetements;
import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Page; 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.arij.vetements.entities.Vetement;
import com.arij.vetements.repos.VetementRepository;
import com.arij.vetements.service.VetementService;

@SpringBootTest
class VetementsApplicationTests {
	
	

	@Autowired
	private VetementRepository vetementRepository;
	@Autowired
	private    VetementService vetementService;
	
	@Test
	public void testCreateVetement() {
	Vetement vet = new Vetement("Pull",70.500,"Pull@gmail.com",new Date());
	vetementRepository.save(vet);
	}
	 @Test
	 public void testFindVetement()
	 {
	 Vetement v = vetementRepository.findById(9L).get();
	 System.out.println(v);
	 }
	 @Test
	 public void testUpdateVetement()
	 {
	 Vetement v = vetementRepository.findById(9L).get();
	 v.setPrixVetement(50.0);
	 vetementRepository.save(v);
	 }
	 @Test
	 public void testDeleteVetement()
	 {
	 vetementRepository.deleteById(10L);;
	 }

	 @Test
	 public void testListerTousProduits()
	 {
	 List<Vetement> vets = vetementRepository.findAll();
	 for (Vetement v : vets)
	 {
	 System.out.println(v);
	 }
	 }
	 
	 @Test
	 public void testFindByNomVetementContains()
	 {
	 Page<Vetement> vets = vetementService.getAllVetementsParPage(0,2);
	 System.out.println(vets.getSize());
	 System.out.println(vets.getTotalElements());
	 System.out.println(vets.getTotalPages());
	 vets.getContent().forEach(v -> {System.out.println(v.toString());
	  });
	 /*ou bien
	 for (Vetement v : vets)
	 {
	 System.out.println(v);
	 } */
	 }



}
