package com.barbearia.application.usecase.categoria;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ExcluirCategoria {

	
	private final CategoriaRepository categoriaRepository;

	public ExcluirCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public void excluir(UUID id) {
		
		categoriaRepository.findById(new CategoriaId(id))
		.orElseThrow(() -> new ApplicationException("Categoria Não Encontrado"));
		
		categoriaRepository.excluir(new CategoriaId(id));
		
	}
}
