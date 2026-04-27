package tn.iteam.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.iteam.entities.Produit;
import tn.iteam.repositories.ProduitRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProduitRepository produitRepository;
    @GetMapping("/produits")
    public List<Produit> findAllProducts()
    {
        return produitRepository.findAll();
    }
    @GetMapping("/produits/{reference}")
    public Optional<Produit> reteaveOneProduct(@PathVariable(value = "reference") Long ref)
    {
        return produitRepository.findById(ref);
    }
    @PostMapping("/produits")
    public Produit save(@RequestBody Produit p)
    {
        return produitRepository.save(p);
    }

}
