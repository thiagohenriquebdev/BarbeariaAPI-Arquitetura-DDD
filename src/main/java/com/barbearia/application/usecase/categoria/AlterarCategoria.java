package com.barbearia.application.usecase.categoria;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AlterarCategoria {

	private final CategoriaRepository categoriaRepository;

	public AlterarCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public CategoriaResponse alterar(UUID id,CategoriaRequest obj) {
		
		 Categoria entity = categoriaRepository
				 .findById(new CategoriaId(id)).orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
		
		 //regra do dominio = nao aceita nome null e string vazia
		entity.alterarNome(obj.nome());
		
		 categoriaRepository.salvar(entity);
		 
		 return CategoriaResponse.from(entity);
	}
}
