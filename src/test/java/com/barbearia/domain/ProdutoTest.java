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
	
	@Test
	@DisplayName ("Produto Deve Diminuir o Estoque")
	void produtoDeveDiminuirQuantidade() {
		
		Produto produto = new Produto("Cerveja",new BigDecimal(5.00), 5, new CategoriaId());
		
		produto.baixarEstoque(2);
		
		assertThat(produto.getQuantidade()).isEqualTo(3);
		
	}
	
	@Test
	@DisplayName ("Produto Deve Aumentar o Estoque")
	void produtoDeveAumentarQuantidade() {
		
		Produto produto = new Produto("Cerveja",new BigDecimal(5.00), 5, new CategoriaId());
		
		produto.voltarParaEstoque(2);
		
		assertThat(produto.getQuantidade()).isEqualTo(7);
		
	}
	
	@Test
	@DisplayName ("Produto Deve Alterar Nome,Quantidade,Preço")
	void produtoDeveAlterar() {
		
		Produto produto = new Produto("Cerveja",new BigDecimal(5.00), 5, new CategoriaId());
		
		produto.alterarProduto("Coca-Cola"  , new BigDecimal("8.00") ,2);
		
		
		assertThat(produto.getNome()).isEqualTo("Coca-Cola");
		assertThat(produto.getValor()).isEqualTo("8.00");
		assertThat(produto.getQuantidade()).isEqualTo(2);
		
		
		
	}
	
	@Test
	@DisplayName("Alterar Categoria do produto")
	void deveAlterarCategoria() {
		
		Categoria categoria = new Categoria("Utilitarios");
		
		Produto produto = new Produto("Cerveja",new BigDecimal(5.00), 5, categoria.getId());
		
		Categoria newCategoria = new Categoria("Bebidas");
		
		produto.alterarCategoria(newCategoria.getId());
		
		assertThat(produto.getCategoriaId()).isEqualTo(newCategoria.getId());
		
	}
	
	@Test
	@DisplayName ("Quantidade insuficiente")
	void naoPodeConsumirMaisQueOEstoque() {
		
		Produto produto = new Produto("Cerveja",new BigDecimal(5.00), 5, new CategoriaId());

		
		DomainException erro = assertThrows(DomainException.class , () -> produto.baixarEstoque(10));
		
		assertThat(erro.getMessage()).isEqualTo("Quantidade insuficiente");
		
	}
	
	
	
	

}
