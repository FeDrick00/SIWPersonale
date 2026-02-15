package it.uniroma3.siw.spring.service;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import it.uniroma3.siw.spring.model.Opera;
import it.uniroma3.siw.spring.repository.OperaRepository;

@Service
public class OperaService {
	
	@Autowired
	private OperaRepository operaRepository;
	
	@Transactional
	public Opera inserisci(Opera opera) {
		return operaRepository.save(opera);  //salva un'opera
	}
	
	@Transactional
	public List<Opera> tutti(){
		return (List<Opera>) operaRepository.findAll(); //trova tutte le opere
	}
	
	@Transactional
	public Optional<Opera> getOperaById(Long id){
		return operaRepository.findById(id);
	}
	
	@Transactional
	public List<Opera> getAllOpereByCollezioneId(Long id){
		return operaRepository.findAllByCollezione_id(id);
	}
	
	@Transactional
	public List<Opera> getAllOpereByArtistaId(Long id){
		return operaRepository.findAllByArtista_id(id);
	}
}
