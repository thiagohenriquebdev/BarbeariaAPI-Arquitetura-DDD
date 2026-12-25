package com.barbearia.infrastructure.entity;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name ="atendimento_produto")
public class ItemAtendimentoEntity {
	
	@Id
	private UUID id;
	
	private int quantidade;
	private BigDecimal valor;
	
	@ManyToOne 
	@JoinColumn (name = "atendimento_id")
	private AtendimentoEntity atendimento;
	
	@ManyToOne
	@JoinColumn (name = "produto_id")
	private ProdutoEntity produto ;

	protected ItemAtendimentoEntity() {
	}

	public ItemAtendimentoEntity(UUID id, int quantidade, BigDecimal valor, AtendimentoEntity atendimento,
			ProdutoEntity produto) {
		this.id = id;
		this.quantidade = quantidade;
		this.valor = valor;
		this.atendimento = atendimento;
		this.produto = produto;
	}

	public UUID getId() {
		return id;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public AtendimentoEntity getAtendimento() {
		return atendimento;
	}

	public ProdutoEntity getProduto() {
		return produto;
	}
	
}
