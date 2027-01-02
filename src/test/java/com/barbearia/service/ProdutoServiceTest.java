package com.barbearia.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.usecase.produto.CadastrarProduto;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;



@ExtendWith(MockitoExtension.class)
public class ProdutoServiceTest {
	
	
	@Mock
	ProdutoRepository produtoRepository;
	
	@Mock
	CategoriaRepository categoriaRepository;
	

	@InjectMocks
	CadastrarProduto cadastrarProduto;
	

	@Test
	void deveCadastrarProduto() {
		
		Categoria categoria = new Categoria("Bebidas");
		
		when(categoriaRepository.findById(categoria.getId())).thenReturn(Optional.of(categoria));
		
		
		ProdutoResponse response = cadastrarProduto.salvar(
				new ProdutoRequest(
						"Coca-Cola",
						new BigDecimal("10.0"),
						3,
						categoria.getId().valor()));

		
		assertThat(response.nome()).isEqualTo("Coca-Cola");
		verify(produtoRepository).salvar(any(Produto.class));
		
	}
	


}
