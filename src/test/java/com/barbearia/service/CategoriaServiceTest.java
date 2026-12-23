package com.barbearia.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.usecase.categoria.CadastrarCategoria;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.repository.CategoriaRepository;

@ExtendWith (MockitoExtension.class)
public class CategoriaServiceTest {
	
	
	@Mock
	private CategoriaRepository categoriaRepository;

	@InjectMocks
	private CadastrarCategoria cadastrarCategoria;


	
	@Test
	public void cadastrarCategoria() {
		
		CategoriaResponse response = cadastrarCategoria.salvar(new CategoriaRequest("Bebidas"));
		
		assertThat(response.nome()).isEqualTo("Bebidas");
		verify(categoriaRepository).salvar(any(Categoria.class));
	}

}
