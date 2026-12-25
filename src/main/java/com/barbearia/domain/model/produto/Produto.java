package com.barbearia.domain.model.produto;

import java.math.BigDecimal;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.categoria.CategoriaId;

public class Produto {
	

	private ProdutoId id;
	private String nome;
	private BigDecimal valor;
	private int quantidade;
	private CategoriaId categoriaId;


	public Produto(String nome, BigDecimal valor, int quantidade, CategoriaId categoriaId) {	
		this(new ProdutoId(),nome,valor,quantidade,categoriaId);
	}

	public Produto(ProdutoId id,String nome,BigDecimal valor , int quantidade,CategoriaId categoriaId) {
		if (nome == null || nome.isBlank()) throw new DomainException("Nome Do Produto Não Pode Ser Null");
		if (categoriaId == null) throw new DomainException("Categoria e Obrigatorio");
		if (valor ==null ||valor.compareTo(BigDecimal.ZERO) <= 0 ) throw new DomainException("Produto Não Pode Ter Valor Negativo ou Menor Que 0.00");
		if (quantidade < 0) throw new DomainException("Produto Não Pode Ter Quantidade Negativo");
		
		this.id =id;
		this.nome = nome;
		this.valor=valor;
		this.quantidade=quantidade;
		this.categoriaId = categoriaId;
	}

	public ProdutoId getId() {
		return id;
	}

	public void setId(ProdutoId id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public CategoriaId getCategoriaId() {
		return categoriaId;
	}

	public void setCategoriaId(CategoriaId categoriaId) {
		this.categoriaId = categoriaId;
	
	}
	
	public void baixarEstoque(int quantidade) {
		if (quantidade <= 0 ) throw new  DomainException("Quantidade tem que ser maior que 0 !");
		if(quantidade > this.quantidade) throw new DomainException("Quantidade insuficiente");
		
		this.quantidade-=quantidade;
	}
	
	public void voltarParaEstoque(int quantidade) {
		if (quantidade <= 0 ) throw new  DomainException("Quantidade tem que ser maior que 0 !");
	
		this.quantidade+=quantidade;
	}
	
	public void alterarNome(String nome , int quantidade , BigDecimal valor) {
		
		if (nome == null || nome.isBlank()) throw new DomainException("Nome Nao Pode Ser Nullo  ou String Vazia !!!");
		if (valor ==null ||valor.compareTo(BigDecimal.ZERO) <= 0 ) throw new DomainException("Valor do produto nao pode ser negativo ou menor que 0.00");	
		if (quantidade < 0) throw new DomainException("Quantidade nao pode ser negativo ou menor que 0");

		this.nome=nome;
		this.quantidade=quantidade;
		this.valor=valor;
		
	}
	
	public void alterarCategoria(CategoriaId categoriaId) {
		
		if (categoriaId== null ) throw new DomainException("Categoria Nao Existe");
		
		this.categoriaId=categoriaId;
		
	}
	
}
