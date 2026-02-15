package it.uniroma3.siw.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.uniroma3.siw.spring.model.Opera;

public interface OperaRepository extends JpaRepository<Opera, Long>{
	List<Opera> findAllByCollezione_id(Long id);
	List<Opera> findAllByArtista_id(Long id);
}
