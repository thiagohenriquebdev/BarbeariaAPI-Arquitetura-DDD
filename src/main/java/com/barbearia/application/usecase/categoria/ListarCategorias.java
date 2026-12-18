package com.barbearia.application.usecase.categoria;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.domain.repository.CategoriaRepository;

@Service
public class ListarCategorias {

	private final CategoriaRepository categoriaRepository;

	public ListarCategorias(CategoriaRepository categoriaRepository) {
		this.categoriaRepository = categoriaRepository;
	}
	
	public List<CategoriaResponse> listar() {
		return categoriaRepository.findAll()
				.stream()
				.map(CategoriaResponse::from)
				.toList();
	}
}
