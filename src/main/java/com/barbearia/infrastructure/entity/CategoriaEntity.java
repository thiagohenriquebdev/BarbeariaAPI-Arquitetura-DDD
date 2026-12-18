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
	
	public CategoriaEntity() {
	}

	public CategoriaEntity(UUID id, String nome, List<ProdutoEntity> produto) {
		this.id = id;
		this.nome = nome;
		this.produto = produto;
	}



	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}



	public List<ProdutoEntity> getProduto() {
		return produto;
	}

	public void setProduto(List<ProdutoEntity> produto) {
		this.produto = produto;
	}

	
	
	
}
