package com.barbearia.infrastructure.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "produto")
public class ProdutoEntity {

	@Id
	private UUID id;
	
	private String nome;
	private BigDecimal valor;
	private int quantidade;
	
	@ManyToOne
	@JoinColumn(name = "categoria_id")
	private CategoriaEntity categoria;

	protected ProdutoEntity() {
	}

	public ProdutoEntity(UUID id, String nome, BigDecimal valor, int quantidade,CategoriaEntity categoria) {
		this.id = id;
		this.nome = nome;
		this.valor = valor;
		this.quantidade = quantidade;
		this.categoria=categoria;
	}

	public UUID getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public CategoriaEntity getCategoria() {
		return categoria;
	}
	
	
	
}
