package com.barbearia.infrastructure.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "categoria")
public class CategoriaEntity {
	
	@Id
	private UUID id;

	private String nome;
	
	@OneToMany (mappedBy = "categoria")
	private List<ProdutoEntity> produto = new ArrayList<>();
	
	protected CategoriaEntity() {
	}

	public CategoriaEntity(UUID id, String nome) {
		this.id = id;
		this.nome = nome;
	}

	public UUID getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public List<ProdutoEntity> getProduto() {
		return produto;
	}
	
}
