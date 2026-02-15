package it.uniroma3.siw.spring.controllore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.uniroma3.siw.spring.controller.validator.CredenzialiValidator;
import it.uniroma3.siw.spring.controller.validator.UtenteValidator;
import it.uniroma3.siw.spring.model.Credenziali;
import it.uniroma3.siw.spring.model.Utente;
import it.uniroma3.siw.spring.service.CredenzialiService;

@Controller
public class AuthenticationController {
	
	@Autowired
	private CredenzialiService credenzialiService;
	
	@Autowired
	private CredenzialiValidator credenzialiValidator;
	
	@Autowired
	private UtenteValidator utenteValidator;
	
	@RequestMapping(value = "/register", method = RequestMethod.GET)
	public String registra(Model model) {
		model.addAttribute("utente", new Utente());
		model.addAttribute("credenziali", new Credenziali());
		return "registrati";
	}
	
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public String registra(@ModelAttribute("utente") Utente utente, @ModelAttribute("credenziali") Credenziali credenziali,
			                     BindingResult UtenteBindingResult, BindingResult CredenzialiBindingResult, Model model) {
		
		this.utenteValidator.validate(utente, UtenteBindingResult);
		this.credenzialiValidator.validate(credenziali, CredenzialiBindingResult);
		if(!UtenteBindingResult.hasErrors() && !CredenzialiBindingResult.hasErrors()) {
			credenziali.setUtente(utente);
			credenzialiService.saveCredenziali(credenziali);
			return "registrazioneConfermata";
		}
		return "registrati";
	}
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String loggin(Model model) {
		return "accedi";
	}
	
	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String slogga(Model model) {
		return "index";
	}
	
	@RequestMapping(value = "/default", method = RequestMethod.GET)
	public String paginaDefault(Model model) {
		
		UserDetails utenteDettagli = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Credenziali credenziali = credenzialiService.getCredenziali(utenteDettagli.getUsername());
		if(credenziali.getRole().equals(Credenziali.ADMIN_ROLE)) {
			return "admin/adminHome";
		}
		return "home";
	}
}
