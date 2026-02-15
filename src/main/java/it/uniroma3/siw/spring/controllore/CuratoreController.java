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
import it.uniroma3.siw.spring.model.Curatore;
import it.uniroma3.siw.spring.repository.CuratoreRepository;
import it.uniroma3.siw.spring.service.CuratoreService;

@Controller
public class CuratoreController {
	
	@Autowired
	private CuratoreRepository curatoreRepository;
	
	@Autowired
	private CuratoreService curatoreService;
	
	@RequestMapping(value = "/curatore", method = RequestMethod.GET)
	public String homeCuratori(Model model) {
		model.addAttribute("listaCuratori", this.curatoreService.tutti());
		model.addAttribute("curatore", new Curatore());
		return "elencoCuratori";
	}
	
	@RequestMapping(value = "/admin/addCuratore", method = RequestMethod.GET)
	public String addCuratore(Model model) {
		model.addAttribute("curatore", new Curatore());
		return "aggiungiCuratore";
	}
	
	@RequestMapping(value = "/admin/addCuratore", method = RequestMethod.POST)
	public String addCuratore(@ModelAttribute("curatore") Curatore curatore, Model model, BindingResult bindingResult) {
		this.curatoreService.inserisci(curatore);
		model.addAttribute("listaCuratori", this.curatoreService.tutti());
		model.addAttribute("curatore", new Curatore());
		return "redirect:/curatore";
	}
	
	@RequestMapping(value = "/admin/editCuratore/{matricola}", method = RequestMethod.GET)
	public String modificaCuratore(@PathVariable("matricola") Long matricola, Model model) {
		model.addAttribute("curatore", this.curatoreRepository.findById(matricola));
		return "editCuratore";
	}
	
	@RequestMapping(value = "/admin/editCuratore", method = RequestMethod.POST)
	public String modificaCuratore(@ModelAttribute("curatore") Curatore curatore, Model model, BindingResult bindingResult){
		System.out.println(curatore.getMatricola());
		this.curatoreService.inserisci(curatore);
		return "redirect:/curatore";
	}
	
	@RequestMapping(value = "/admin/deleteCuratore/{matricola}", method = RequestMethod.GET)
	public String cancellaCuratore(@PathVariable("matricola") Long matricola, Model model) {
		Optional<Curatore> optional = curatoreRepository.findById(matricola);
		model.addAttribute("curatore", optional.get());
		return "cancellaCuratore";
	}
	
	@RequestMapping(value = "/admin/doDeleteCuratore", method = RequestMethod.POST)
	public String cancellaCuratore(@ModelAttribute("curatore") Curatore curatore, Model model, BindingResult bindingResult){
		System.out.println(curatore.getMatricola());
		this.curatoreRepository.deleteById(curatore.getMatricola());
		return "redirect:/curatore";
	}
	
}
