package com.arij.vetements.service;

import java.util.List;


import org.springframework.data.domain.Page;

import com.arij.vetements.entities.Vetement;
import com.arij.vetements.entities.Collection;
public interface VetementService {
	
	Vetement saveVetement(Vetement v);
	Vetement updateVetement(Vetement v);
	void deleteVetement(Vetement v);
	 void deleteVetementById(Long id);
	Vetement getVetement (Long id);
	List<Vetement> getAllVetements();
	Page getAllVetementsParPage(int page, int size);

	List<Vetement> findByNom(String nom);
	List<Vetement> findByNomContains (String nom); 
	List<Vetement> findByNomPrix(String nom, Double prix);
	List<Vetement> findByCollection(Collection collection);
	List<Vetement> findByCollectionIdCol(Long id);
	List<Vetement> findByOrderByNomAsc();
	List<Vetement> trierVetementsNomsPrix ();
	
	List<Collection> getAllCollections();


}
