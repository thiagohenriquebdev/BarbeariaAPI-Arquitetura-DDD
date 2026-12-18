package com.barbearia.domain.model.categoria;

import com.barbearia.domain.exception.DomainException;


public class Categoria {


	private CategoriaId id;
	
	private String nome;

	public Categoria(CategoriaId id,String nome) {
		if (nome == null) throw new DomainException("Nome E Obrigatorio!!!");
		this.id = id;
		this.nome = nome;
	}
	
	public Categoria(String nome) {
		
		this(new CategoriaId(),nome);
	}

	public CategoriaId getId() {
		return id;
	}

	public void setId(CategoriaId id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void alterarNome(String nome) {
		
		if (nome ==null || nome.isBlank()) throw new DomainException("Nome da Categoria Obrigatorio");
		
		this.nome=nome;
	}

	
	

	
	
	
}
