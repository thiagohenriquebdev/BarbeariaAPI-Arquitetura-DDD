package com.barbearia.domain.model.cliente;

import com.barbearia.domain.exception.DomainException;

public class Cliente {
	
	private ClienteId id;
	private String nome;
	
	
	public Cliente(ClienteId id, String nome) {
		super();
		if (nome ==null || nome.isBlank()) throw new DomainException("Nome nao Pode Ser Null e String Vazia");
		
		this.id = id;
		this.nome = nome;

	}

	public Cliente(String nome) {
		this(new ClienteId(),nome);
	}

	public ClienteId getId() {
		return id;
	}

	public void setId(ClienteId id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void alterarNome(String nome) {
		
		if (nome ==null || nome.isBlank()) throw new DomainException("Nome nao Pode Ser Null e String Vazia");
		
		this.nome=nome;
	}
}
