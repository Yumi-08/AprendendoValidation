package com.projetoAprendendoValidation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoAprendendoValidation.entity.Drogaria;
import com.projetoAprendendoValidation.service.DrogariaService;

@RestController
@RequestMapping("/drogaria")
public class DrogariaController {
	@Autowired
	private DrogariaService drogariaService;

	public DrogariaController(DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> buscarDrogariaId(@PathVariable Long id) {
		Drogaria drogaria = drogariaService.buscarDrogariaPorId(id);
		if (drogaria != null) {
			return ResponseEntity.ok(drogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Drogaria>> buscarTodosDrogarias() {
		List<Drogaria> produtos = drogariaService.buscarTodosDrogarias();
		return ResponseEntity.ok(produtos);
	}

	@PostMapping("/")
	public ResponseEntity<Drogaria> salvaProduto(@RequestBody Drogaria drogaria) {
		Drogaria saveDrogaria = drogariaService.salvarDrogaria(drogaria);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveDrogaria);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alteraProdutos(@PathVariable Long id, @RequestBody Drogaria drogaria) {
		Drogaria atualizaDrogaria = drogariaService.atualizarDrogaria(id, drogaria);
		if (atualizaDrogaria != null) {
			return ResponseEntity.ok(atualizaDrogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Drogaria> apagaDrogaria(@PathVariable Long id) {
		boolean apagaDrogaria = drogariaService.apagarDrogaria(id);
		if (apagaDrogaria) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
