package com.arij.vetements;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.arij.vetements.entities.Collection;
import com.arij.vetements.entities.Vetement;
import com.arij.vetements.repos.VetementRepository;
import com.arij.vetements.service.VetementService;

@SpringBootTest
class VetementsApplicationTests {

    @Autowired
    private VetementRepository vetementRepository;
    @Autowired
    private VetementService vetementService;

    @Test
    public void testCreateVetement() {
        Vetement vet = new Vetement("Robe", 70.500, "robe@shopmode.tn", new Date());
        vetementRepository.save(vet);
    }

    @Test
    public void testFindVetement() {
        Vetement v = vetementRepository.findById(13L).get();
        System.out.println(v);
    }

    @Test
    public void testUpdateVetement() {
        Vetement v = vetementRepository.findById(13L).get();
        v.setPrix(50.0);
        vetementRepository.save(v);
    }

    @Test
    public void testDeleteVetement() {
        vetementRepository.deleteById(10L);
    }

    @Test
    public void testListerTousVetements() {
        List<Vetement> vets = vetementRepository.findAll();
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testFindByNomContains() {
        Page<Vetement> vets = vetementService.getAllVetementsParPage(0, 2);
        System.out.println(vets.getSize());
        System.out.println(vets.getTotalElements());
        System.out.println(vets.getTotalPages());
        vets.getContent().forEach(v -> {
            System.out.println(v.toString());
        });
    }

    @Test
    public void testFindVetementByNom() {
        List<Vetement> vets = vetementRepository.findByNom("T-shirt");
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testFindVetementByNomContains() {
        List<Vetement> vets = vetementRepository.findByNomContains("o");
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testfindByNomPrix() {
        List<Vetement> vets = vetementRepository.findByNomPrix("Veste", 20.0);
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testfindByCollection() {
        Collection col = new Collection();
        col.setIdCol(2L);
        List<Vetement> vets = vetementRepository.findByCollection(col);
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void findByCollectionIdCol() {
        List<Vetement> vets = vetementRepository.findByCollectionIdCol(1L);
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testfindByOrderByNomAsc() {
        List<Vetement> vets = vetementRepository.findByOrderByNomAsc();
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }

    @Test
    public void testTrierVetementsNomPrix() {
        List<Vetement> vets = vetementRepository.trierVetementsNomPrix();
        for (Vetement v : vets) {
            System.out.println(v);
        }
    }
}