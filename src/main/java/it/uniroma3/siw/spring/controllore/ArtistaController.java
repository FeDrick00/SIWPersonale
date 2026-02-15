package it.uniroma3.siw.spring.controllore;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.uniroma3.siw.spring.model.Artista;
import it.uniroma3.siw.spring.model.Opera;
import it.uniroma3.siw.spring.repository.ArtistaRepository;
import it.uniroma3.siw.spring.service.ArtistaService;
import it.uniroma3.siw.spring.service.OperaService;

@Controller
public class ArtistaController {
	
	@Autowired
	private ArtistaRepository artistaRepository;
	
	@Autowired
	private ArtistaService artistaService;
	
	@Autowired
	private OperaService operaService;
	
	
	@RequestMapping(value = "/artista", method = RequestMethod.GET)
	public String homeArtisti(Model model) {
		model.addAttribute("listaArtisti", this.artistaService.tutti());
		model.addAttribute("artista", new Artista());
		return "elencoArtisti";
	}
	
	
	@RequestMapping(value = "/artista/{id}", method = RequestMethod.GET)
	public String homeOperaArtisti(@PathVariable("id") Long id, Model model) {

	    Optional<Artista> artistaOptional = artistaRepository.findById(id);

	    if(artistaOptional.isPresent()) {
	        model.addAttribute("artista", artistaOptional.get());
	        model.addAttribute("listaOpere", this.operaService.getAllOpereByArtistaId(id));
	        return "elencoOperePerArtista";
	    }

	    return "redirect:/artista";
	}
	
	@RequestMapping(value = "/admin/addArtista", method = RequestMethod.GET)
	public String addArtista(Model model) {
		model.addAttribute("artista", new Artista());
		return "aggiungiArtista";
	}
	
	@RequestMapping(value = "/admin/addArtista", method = RequestMethod.POST)
	public String addArtista(@ModelAttribute("artista") Artista artista, Model model, BindingResult bindingResult) {
		this.artistaService.inserisci(artista);
		model.addAttribute("listaArtisti", this.artistaService.tutti());
		model.addAttribute("artista", new Artista());
		return "redirect:/artista";
	}
	
	@RequestMapping(value = "/admin/editArtista/{id}", method = RequestMethod.GET)
	public String modificaArtista(@PathVariable("id") Long id, Model model) {
		model.addAttribute("artista", this.artistaRepository.findById(id));
		return "editArtista";
	}
	
	@RequestMapping(value = "/admin/editArtista", method = RequestMethod.POST)
	public String modificaArtista(@ModelAttribute("artista") Artista artista, Model model, BindingResult bindingResult){
		System.out.println(artista.getId());
		this.artistaService.inserisci(artista);
		return "redirect:/artista";
	}
	
	@RequestMapping(value = "/admin/deleteArtista/{id}", method = RequestMethod.GET)
	public String cancellaArtista(@PathVariable("id") Long id, Model model) {
		Optional<Artista> optional = artistaRepository.findById(id);
		model.addAttribute("artista", optional.get());
		return "cancellaArtista";
	}
	
	@RequestMapping(value = "/admin/doDeleteArtista", method = RequestMethod.POST)
	public String cancellaArtista(@ModelAttribute("artista") Artista artista, Model model, BindingResult bindingResult){
		System.out.println(artista.getId());
		this.artistaRepository.deleteById(artista.getId());
		return "redirect:/artista";
	}
	
}
