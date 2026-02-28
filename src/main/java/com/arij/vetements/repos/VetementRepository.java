package com.arij.vetements.repos;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.arij.vetements.entities.Collection;
import com.arij.vetements.entities.Vetement;

public interface VetementRepository extends JpaRepository<Vetement, Long> {
	
	List<Vetement> findByNom(String nom);
	List<Vetement> findByNomContains(String nom);

	@Query("select v from Vetement v where v.nom like %:nom and v.prix >= :prix")
	List<Vetement> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);

	@Query("select v from Vetement v where v.collection = ?1")
	List<Vetement> findByCollection(Collection collection);
	List<Vetement> findByCollectionIdCol(Long id);

	List<Vetement> findByOrderByNomAsc();

	@Query("select v from Vetement v order by v.nom ASC, v.prix DESC")
	List<Vetement> trierVetementsNomPrix();
}