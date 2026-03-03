package com.projetoAprendendoValidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoAprendendoValidation.entity.Drogaria;
import com.projetoAprendendoValidation.repository.DrogariaRepository;
@Service
public class DrogariaService {
	final private DrogariaRepository drogariaRepository;

	public DrogariaService(DrogariaRepository drogariaRepository) {
		this.drogariaRepository = drogariaRepository;
	}

	public List<Drogaria> buscarTodosDrogarias() {
		return drogariaRepository.findAll();
	}

	public Drogaria buscarDrogariaPorId(Long id) {
		Optional<Drogaria> drogaria = drogariaRepository.findById(id);
		return drogaria.orElse(null);
	}

	public Drogaria salvarDrogaria(Drogaria atDrogaria) {
		return drogariaRepository.save(atDrogaria);
	}

	public Drogaria atualizarDrogaria(Long id, Drogaria atDrogaria) {
		Optional<Drogaria> exeDrogaria = drogariaRepository.findById(id);
		if (exeDrogaria.isPresent()) {
			atDrogaria.setId(id);
			return drogariaRepository.save(atDrogaria);
		} else {
			return null;
		}
	}

	public Boolean apagarDrogaria(Long id) {
		Optional<Drogaria> exeDrogaria = drogariaRepository.findById(id);
		if (exeDrogaria.isPresent()) {
			drogariaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
