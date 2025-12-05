package com.example.Inscription.controller;

import com.example.Inscription.model.Inscription;
import com.example.Inscription.service.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscription")
public class InscriptionController {
    @Autowired
    private InscriptionService inscriptionService;

    @PostMapping("/add")
    public String add(@RequestBody Inscription inscription){
        inscriptionService.addInscription(inscription);
        return "Inscription added";
    }
    @GetMapping("/")
    public List<Inscription> getInscriptions(){
        return inscriptionService.getAllInscriptions();
    }
    @GetMapping("/{id}")
    public String getInscriptionById(@PathVariable int id){
        inscriptionService.getInscriptionById(id);
        return "Inscription found";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteInscriptionById(@PathVariable int id){
        inscriptionService.deleteInscription(id);
        return "Inscription deleted";
    }

    @PutMapping("/modify")
    public String updateInscription(@RequestBody Inscription inscription){
        inscriptionService.updateInscription(inscription);
        return "Inscription updated";
    }

    @GetMapping("/statut/{id}")
    public String statut(@PathVariable int id){
        return inscriptionService.getStatut(id);
    }

    @PostMapping("/statut/{id}/{nouvStatut}")
    public String updateStatut(@PathVariable int id, @PathVariable String nouvStatut){
        inscriptionService.updateStatut(id, nouvStatut);
        return "Inscription status updated";
    }

    @GetMapping("/admission/{id}")
    public Boolean admission(@PathVariable int id){
        return inscriptionService.verifAdmission(id);
    }

    @PostMapping("/licence/{id}/{v}")
    public String updateLicence(@PathVariable int id, @PathVariable Boolean v){
        inscriptionService.updateLicence(id, v);
        return "licence updated";
    }

    @PostMapping("/master/{id}/{v}")
    public String updateMaster(@PathVariable int id, @PathVariable Boolean v){
        inscriptionService.updateMaster(id, v);
        return "master updated";
    }

    @GetMapping("/nbLicence")
    public int nbLicence(){
        return inscriptionService.nbLicence();
    }
    @GetMapping("/nbMaster")
    public int nbMaster(){
        return inscriptionService.nbMaster();
    }
    @GetMapping("/nb/{statut}")
    public int nbParStatut(@PathVariable String statut){
        return inscriptionService.nbParStatut(statut);
    }

    @GetMapping("/paiement/{id}")
    public Boolean getPaiement(@PathVariable int id){
        return inscriptionService.verifPaiement(id);
    }

}
