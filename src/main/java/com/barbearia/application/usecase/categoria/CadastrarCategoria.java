package com.barbearia.application.usecase.categoria;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.repository.CategoriaRepository;

@Service
public class CadastrarCategoria {
	
	private final CategoriaRepository categoriaRepository;

	public CadastrarCategoria(CategoriaRepository categoriaRepository) {	
		this.categoriaRepository = categoriaRepository;
	}
	
	public CategoriaResponse salvar(CategoriaRequest obj) {
		
		 Categoria categoria = new Categoria(obj.nome());
		 
		  categoriaRepository.salvar(categoria);
		  
		  return CategoriaResponse.from(categoria);
	}

}
