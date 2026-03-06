package com.arij.vetements.service;

import java.util.List;


import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.arij.vetements.entities.Collection;
import com.arij.vetements.entities.Vetement;
import com.arij.vetements.repos.CollectionRepository;
import com.arij.vetements.repos.VetementRepository;


@Service
public class VetementServiceImp implements VetementService {

	@Autowired
	VetementRepository vetementRepository;
	
	@Override
	public Vetement saveVetement(Vetement v) {
		return vetementRepository.save(v);
	}

	@Override
	public Vetement updateVetement(Vetement v) {
		return vetementRepository.save(v);
	}

	@Override
	public void deleteVetement(Vetement v) {
		vetementRepository.delete(v);
		
	}

	@Override
	public void deleteVetementById(Long id) {
		vetementRepository.deleteById(id);
		
	}

	@Override
	public Vetement getVetement(Long id) {
		
		return vetementRepository.findById(id).get();
	}

	@Override
	public List<Vetement> getAllVetements() {
		
		return vetementRepository.findAll();
	}

	@Override
	public Page getAllVetementsParPage(int page, int size) {
		return  vetementRepository.findAll(PageRequest.of(page, size));
				
	}
	
	
	@Override
	public List<Vetement> findByNom(String nom){
		return vetementRepository.findByNom(nom);
	}
	@Override
	public List<Vetement> findByNomContains (String nom){
		return vetementRepository.findByNomContains(nom);


	}
	@Override
	public List<Vetement> findByNomPrix(String nom, Double prix){
		return vetementRepository.findByNomPrix(nom,prix);
	}
	@Override
	public List<Vetement> findByCollection(Collection collection){
		return vetementRepository.findByCollection(collection);
	}
	@Override
	public List<Vetement> findByCollectionIdCol(Long id){
		return vetementRepository.findByCollectionIdCol(id);
	}
	@Override
	public List<Vetement> findByOrderByNomAsc(){
		return vetementRepository.findByOrderByNomAsc();

	}
	@Override
	public List<Vetement> trierVetementsNomsPrix (){
		return vetementRepository.trierVetementsNomPrix();

		
	}
	
	@Autowired
	CollectionRepository collectionRepository;
	
	@Override
	public List<Collection> getAllCollections() {
		// TODO Auto-generated method stub
		return collectionRepository.findAll();
	}





}
