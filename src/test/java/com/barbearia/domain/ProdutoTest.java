package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.model.produto.Produto;

public class ProdutoTest {
	
	@Test
	@DisplayName ("Nome Do Produto Não Pode Ser Null")
	void produtoNomeNull() {
		
		Categoria categoria = new Categoria(new CategoriaId(),"Bebida");
		
		DomainException erro = assertThrows(DomainException.class,() -> new Produto(null,"",new BigDecimal(10), 5, categoria.getId()));
		
		assertThat(erro.getMessage()).isEqualTo("Nome Do Produto Não Pode Ser Null");
		
	}
	
	@Test
	@DisplayName("Produto Não Pode Ter Valor Negativo ou Menor Que 0.00")
	void produtoValorNegativo() {
		
		Categoria categoria = new Categoria(new CategoriaId(),"Bebida");
		
		DomainException erroValorNegativo = assertThrows(DomainException.class,() -> new Produto("Coca-Cola",new BigDecimal(-20), 5, categoria.getId()));

		
		assertThat(erroValorNegativo.getMessage()).isEqualTo("Produto Não Pode Ter Valor Negativo ou Menor Que 0.00");
		
	}
	
	@Test
	@DisplayName("Produto Não Pode Ter Quantidade Negativo")
	void produtoQuantidadeNegativo() {
		
		Categoria categoria = new Categoria(new CategoriaId(),"Bebida");
		
		DomainException erro = assertThrows(DomainException.class,() -> new Produto("Coca-Cola",new BigDecimal(55),-5,categoria.getId()));
		
		assertThat(erro.getMessage()).isEqualTo("Produto Não Pode Ter Quantidade Negativo");
		
	}
	
	@Test
	@DisplayName("Categoria e Obrigatorio")
	void produtoComCategoriaNull() {
		
		
		DomainException erro = assertThrows(DomainException.class,() -> new Produto("Coca-Cola",new BigDecimal(55), 10,null));
		
		assertThat(erro.getMessage()).isEqualTo("Categoria e Obrigatorio");
	}
	

}
