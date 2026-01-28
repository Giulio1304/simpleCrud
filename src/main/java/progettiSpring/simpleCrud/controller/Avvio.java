package progettiSpring.simpleCrud.controller;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import progettiSpring.simpleCrud.model.Utente;
import progettiSpring.simpleCrud.repository.IRepoUtente;



@RestController // Indica se vuoi lavorare a 3 livelli o n livelli (in questo caso microservizi a n livelli) altrimenti (@Controller monolite 3 livelli)
public class Avvio {
	@Autowired
	IRepoUtente iru;

	
	@GetMapping("/saluto") // tra le parentesi endpoint del metodo
	public String saluto() {
		return "Ciao";
	}
	
	@GetMapping("/saluto2") // tra le parentesi endpoint del metodo
	public String saluto(@RequestParam String parte1, String parte2) {
		return parte1 +" "+ parte2;
	}
	
	@GetMapping("/upsert")
	public String upsert(Utente utente){
		iru.save(utente);
		return "Inserimento avvenuto con successo";
	}
	
	@GetMapping("/readAll")
	public List<Utente> readAll(){
		return iru.findAll() ;
	}
	
	@GetMapping("/readOne")
	//Utilizziamo Optional per riferirci alla classe Model con più metodi, Optional è una classe Model con più metodi
	public Utente readOne(@RequestParam int id){
		return iru.findById(id);
	}
	
	@GetMapping("/remove")
	public String remove(@RequestParam int id){
		iru.deleteById(id);
		return "Rimozione avvenuta con successo!"; 
	}
	
	
}
