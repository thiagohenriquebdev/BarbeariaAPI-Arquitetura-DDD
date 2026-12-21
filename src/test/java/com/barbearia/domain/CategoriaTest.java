package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.categoria.Categoria;

public class CategoriaTest {
	
	@Test
	@DisplayName("Nome Da Categoria e Obrigatorio")
	public void nomeNull() {

		
		DomainException erro = assertThrows(DomainException.class,() -> new Categoria(null));
		
		assertThat(erro.getMessage()).isEqualTo("Nome Da Categoria e Obrigatorio");
		
	}
	
	@Test
	@DisplayName("Alterar Nome Da Categoria Não Pode Ser Null")
	public void alterarNull() {

		Categoria categoria = new Categoria("Bebidas");
		
		DomainException erro = assertThrows(DomainException.class,() -> categoria.alterarNome(null));
		
		assertThat(erro.getMessage()).isEqualTo("Alterar Nome Da Categoria Não Pode Ser Null");
		
	}

}
