package com.barbearia.domain.model.categoria;

import com.barbearia.domain.exception.DomainException;


public class Categoria {


	private CategoriaId id;
	
	private String nome;

	public Categoria(CategoriaId id,String nome) {
		if (nome == null || nome.isBlank()) throw new DomainException("Nome Da Categoria e Obrigatorio");
		this.id = id;
		this.nome = nome;
	}
	
	public Categoria(String nome) {
		
		this(new CategoriaId(),nome);
	}
	
	public CategoriaId getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public void alterarNome(String nome) {
		
		if (nome ==null || nome.isBlank()) throw new DomainException("Alterar Nome Da Categoria Não Pode Ser Null");
		
		this.nome=nome;
	}

	
	

	
	
	
}
