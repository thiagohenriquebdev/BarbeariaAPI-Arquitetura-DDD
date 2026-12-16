package com.barbearia.domain.model.atendimento;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.produto.ProdutoId;

public class ItemAtendimento {

	private ItemAtendimentoId id;
	private int quantidade;
	private double valorUnitario;
	
	private ProdutoId produtoId;

	public ItemAtendimento(ItemAtendimentoId id,ProdutoId produtoId, int quantidade, double valorUnitario) {
		super();
		if (quantidade <= 0 ) throw new DomainException("Quantidade não pode ser menor ou igual a 0");
		if (valorUnitario <= 0  ) throw new DomainException("Valor não pode ser menor ou igual a 0");
		this.id = id;
		this.produtoId=produtoId;
		this.quantidade = quantidade;
		this.valorUnitario = valorUnitario;
	}
	
	public ItemAtendimento(ProdutoId produtoId,int quantidade,double valor_unitario) {
		this(new ItemAtendimentoId(),produtoId,quantidade,valor_unitario);
	}

	public ItemAtendimentoId getId() {
		return id;
	}

	public void setId(ItemAtendimentoId id) {
		this.id = id;
	}

	public void setValorUnitario(double valorUnitario) {
		this.valorUnitario = valorUnitario;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getValorUnitario() {
		return valorUnitario;
	}

	public double getSubTotal() {
		return valorUnitario * quantidade;
	}

	public ProdutoId getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(ProdutoId produtoId) {
		this.produtoId = produtoId;
	}
	
}
