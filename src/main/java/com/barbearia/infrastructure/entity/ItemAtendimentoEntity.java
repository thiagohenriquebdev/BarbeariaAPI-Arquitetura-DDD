package com.barbearia.infrastructure.entity;

import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name ="atendimento_produto")
public class ItemAtendimentoEntity {
	
	@Id
	private UUID id;
	
	private int quantidade;
	private double valor;
	
	@ManyToOne 
	@JoinColumn (name = "atendimento_id")
	private AtendimentoEntity atendimento;
	
	@ManyToOne
	@JoinColumn (name = "produto_id")
	private ProdutoEntity produto ;

	public ItemAtendimentoEntity() {
	}

	public ItemAtendimentoEntity(UUID id, int quantidade, double valor, AtendimentoEntity atendimento,
			ProdutoEntity produto) {
		super();
		this.id = id;
		this.quantidade = quantidade;
		this.valor = valor;
		this.atendimento = atendimento;
		this.produto = produto;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public AtendimentoEntity getAtendimento() {
		return atendimento;
	}

	public void setAtendimento(AtendimentoEntity atendimento) {
		this.atendimento = atendimento;
	}

	public ProdutoEntity getProduto() {
		return produto;
	}

	public void setProduto(ProdutoEntity produto) {
		this.produto = produto;
	}
	
	
	
}
