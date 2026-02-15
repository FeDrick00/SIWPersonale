package it.uniroma3.siw.spring.controllore;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.uniroma3.siw.spring.model.Artista;
import it.uniroma3.siw.spring.model.Collezione;
import it.uniroma3.siw.spring.repository.CollezioneRepository;
import it.uniroma3.siw.spring.repository.CuratoreRepository;
import it.uniroma3.siw.spring.service.CollezioneService;
import it.uniroma3.siw.spring.service.OperaService;


@Controller
public class CollezioneController {
	
	@Autowired
	private OperaService operaService;
	
	@Autowired
	private CollezioneService collezioneService;
	
	@Autowired
	private CollezioneRepository collezioneRepository;
	
	@Autowired
	private CuratoreRepository curatoreRepository;
	
	@RequestMapping(value = "/collezione", method = RequestMethod.GET)
	public String homeCollezioni(Model model) {
		model.addAttribute("listaCollezioni", this.collezioneService.tutti());
		model.addAttribute("collezione", new Collezione());
		return "elencoCollezioni";
	}
	
	@RequestMapping(value = "/collezione/{id}", method = RequestMethod.GET)
	public String homeOperaCollezioni(@PathVariable("id") Long id, Model model) {

	    Optional<Collezione> collezioneOptional = collezioneRepository.findById(id);

	    if(collezioneOptional.isPresent()) {
	        model.addAttribute("collezione", collezioneOptional.get());
	        model.addAttribute("listaOpere", this.operaService.getAllOpereByCollezioneId(id));
	        return "elencoOperePerCollezione";
	    }

	    return "redirect:/collezione";
	}
	
	@RequestMapping(value = "/admin/addCollezione", method = RequestMethod.GET)
	public String addCollezione(Model model) {
		model.addAttribute("collezione", new Collezione());
		model.addAttribute("listaCuratori", this.curatoreRepository.findAll());
		return "aggiungiCollezione";
	}
	
	@RequestMapping(value = "/admin/addCollezione", method = RequestMethod.POST)
	public String addCollezione(@ModelAttribute("collezione") Collezione collezione, Model model, BindingResult bindingResult) {
		this.collezioneService.inserisci(collezione);
		model.addAttribute("listaCollezioni", this.collezioneService.tutti());
		model.addAttribute("collezione", new Collezione());
		return "redirect:/collezione";
	}
	
	@RequestMapping(value = "/admin/editCollezione/{id}", method = RequestMethod.GET)
	public String modificaCollezione(@PathVariable("id") Long id, Model model) {
		model.addAttribute("listaCuratori", this.curatoreRepository.findAll());
		model.addAttribute("collezione", this.collezioneRepository.findById(id));
		return "editCollezione";
	}
	
	@RequestMapping(value = "/admin/editCollezione", method = RequestMethod.POST)
	public String modificaCollezione(@ModelAttribute("collezione") Collezione collezione, Model model, BindingResult bindingResult){
		System.out.println(collezione.getId());
		this.collezioneService.inserisci(collezione);
		return "redirect:/collezione";
	}
	
	@RequestMapping(value = "/admin/deleteCollezione/{id}", method = RequestMethod.GET)
	public String cancellaCollezione(@PathVariable("id") Long id, Model model) {
		Optional<Collezione> optional = collezioneRepository.findById(id);
		model.addAttribute("collezione", optional.get());
		return "cancellaCollezione";
	}
	
	@RequestMapping(value = "/admin/doDeleteCollezione", method = RequestMethod.POST)
	public String cancellaCollezione(@ModelAttribute("collezione") Collezione collezione, Model model, BindingResult bindingResult){
		System.out.println(collezione.getId());
		this.collezioneRepository.deleteById(collezione.getId());
		return "redirect:/collezione";
	}
	
}
