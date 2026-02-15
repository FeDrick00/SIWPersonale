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
import org.springframework.web.bind.annotation.RequestParam;

import it.uniroma3.siw.spring.model.Opera;
import it.uniroma3.siw.spring.repository.ArtistaRepository;
import it.uniroma3.siw.spring.repository.CollezioneRepository;
import it.uniroma3.siw.spring.repository.OperaRepository;
import it.uniroma3.siw.spring.service.OperaService;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Controller
public class OperaController {
	
	@Autowired
	private CollezioneRepository collezioneRepository;

	@Autowired
	private OperaService operaService;
	
	@Autowired
	private OperaRepository operaRepository;
	
	@Autowired
	private ArtistaRepository artistaRepository;
	
	@RequestMapping(value = "/opera", method = RequestMethod.GET)
	public String home(Model model) {
		model.addAttribute("listaOpere", this.operaService.tutti());
		model.addAttribute("opera", new Opera());
		return "elencoOpere";
	}
	
	
	@RequestMapping(value = "/admin/addOpera", method = RequestMethod.GET)
	public String add(Model model) {
		model.addAttribute("opera", new Opera());
		model.addAttribute("listaCollezioni", this.collezioneRepository.findAll());
		model.addAttribute("listaArtisti", this.artistaRepository.findAll());
		return "aggiungiOpera";
	}
	
	
	@RequestMapping(value = "/admin/edit/{id}", method = RequestMethod.GET)
	public String modifica(@PathVariable("id") Long id, Model model) {
		model.addAttribute("listaCollezioni", this.collezioneRepository.findAll());
		model.addAttribute("listaArtisti", this.artistaRepository.findAll());
		model.addAttribute("opera", this.operaRepository.findById(id));
		return "editOpera";
	}
	
	
	@RequestMapping(value = "/admin/edit", method = RequestMethod.POST)
	public String modifica(@ModelAttribute("opera") Opera opera,
	                       @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
		
	    Opera operaDB = operaRepository.findById(opera.getId()).get();

	    if (file != null && !file.isEmpty()) {
	        String uploadDir = "D:/ImmaginiSIW/";
	        Files.createDirectories(Paths.get(uploadDir));

	        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        Path path = Paths.get(uploadDir + fileName);
	        Files.write(path, file.getBytes());

	        operaDB.setImmagine(fileName); //nuova immagine
	    }

	    operaDB.setTitolo(opera.getTitolo());
	    operaDB.setDataRealizzazione(opera.getDataRealizzazione());
	    operaDB.setDescrizione(opera.getDescrizione());
	    operaDB.setArtista(opera.getArtista());
	    operaDB.setCollezione(opera.getCollezione());

	    operaService.inserisci(operaDB);

	    return "redirect:/opera";
	}
	
	@RequestMapping(value = "/admin/delete/{id}", method = RequestMethod.GET)
	public String cancella(@PathVariable("id") Long id, Model model) {
		Optional<Opera> optional = operaRepository.findById(id);
		model.addAttribute("opera", optional.get());
		return "cancellaOpera";
	}
	
	@RequestMapping(value = "/admin/doDelete", method = RequestMethod.POST)
	public String cancella(@ModelAttribute("opera") Opera opera, Model model, BindingResult bindingResult){
		System.out.println(opera.getId());
		this.operaRepository.deleteById(opera.getId());
		return "redirect:/opera";
	}
	
	@RequestMapping(value = "/admin/addOpera", method = RequestMethod.POST)
	public String add(@ModelAttribute("opera") Opera opera,
	                  @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {

		 if (file != null && !file.isEmpty()) {
		        try {
		            String uploadDir = "D:/ImmaginiSIW/";
		            Files.createDirectories(Paths.get(uploadDir));
		            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

		            Path path = Paths.get(uploadDir + fileName);
		            Files.write(path, file.getBytes());

		            opera.setImmagine(fileName);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }


	    operaService.inserisci(opera);
	    return "redirect:/opera";
	}
}