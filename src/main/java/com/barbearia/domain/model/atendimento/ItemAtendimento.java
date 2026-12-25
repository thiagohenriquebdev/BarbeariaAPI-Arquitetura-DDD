package com.barbearia.domain.model.atendimento;

import java.math.BigDecimal;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.produto.ProdutoId;

public class ItemAtendimento {

	private ItemAtendimentoId id;
	private int quantidade;
	private BigDecimal valorUnitario;
	
	private ProdutoId produtoId;

	public ItemAtendimento(ItemAtendimentoId id,ProdutoId produtoId, int quantidade, BigDecimal valorUnitario) {
		if (quantidade <= 0 ) throw new DomainException("Quantidade não pode ser menor ou igual a 0");
		if (valorUnitario.compareTo(BigDecimal.ZERO) <= 0) throw new DomainException("Valor não pode ser menor ou igual a 0");
		this.id = id;
		this.produtoId=produtoId;
		this.quantidade = quantidade;
		this.valorUnitario = valorUnitario;
	}
	
	public ItemAtendimento(ProdutoId produtoId,int quantidade,BigDecimal valorUnitario) {
		this(new ItemAtendimentoId(),produtoId,quantidade,valorUnitario);
	}

	public ItemAtendimentoId getId() {
		return id;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public BigDecimal getValorUnitario() {
		return valorUnitario;
	}

	public BigDecimal getSubTotal() {
		return valorUnitario.multiply(BigDecimal.valueOf(quantidade));

	}

	public ProdutoId getProdutoId() {
		return produtoId;
	}

}
