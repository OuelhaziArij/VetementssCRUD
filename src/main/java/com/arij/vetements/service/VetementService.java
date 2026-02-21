package com.arij.vetements.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.arij.vetements.entities.Vetement;

public interface VetementService {
	
	Vetement saveVetement(Vetement v);
	Vetement updateVetement(Vetement v);
	void deleteVetement(Vetement v);
	 void deleteVetementById(Long id);
	Vetement getVetement (Long id);
	List<Vetement> getAllVetements();
	
	Page getAllVetementsParPage(int page, int size);

	

}
