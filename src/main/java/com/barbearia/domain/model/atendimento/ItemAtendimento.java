package com.barbearia.domain.model.atendimento;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.produto.ProdutoId;

public class ItemAtendimento {

	private ItemAtendimentoId id;
	private int quantidade;
	private double valor_unitario;
	
	private ProdutoId produtoId;

	public ItemAtendimento(ItemAtendimentoId id,ProdutoId produtoId, int quantidade, double valor_unitario) {
		super();
		if (quantidade < 0 ) throw new DomainException("Quantidade não pode ser null ou menor que 0");
		if (valor_unitario < 0  ) throw new DomainException("Valor não pode ser null ou menor que 0");
		this.id = id;
		this.produtoId=produtoId;
		this.quantidade = quantidade;
		this.valor_unitario = valor_unitario;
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

	public void setValor_unitario(double valor_unitario) {
		this.valor_unitario = valor_unitario;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getValor_unitario() {
		return valor_unitario;
	}

	public double getSubTotal() {
		return valor_unitario * quantidade;
	}

	public ProdutoId getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(ProdutoId produtoId) {
		this.produtoId = produtoId;
	}
	
}
