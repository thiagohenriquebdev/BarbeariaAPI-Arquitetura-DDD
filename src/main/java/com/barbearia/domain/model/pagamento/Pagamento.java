package com.barbearia.domain.model.pagamento;

import java.math.BigDecimal;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusPagamento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.AtendimentoId;

public class Pagamento {
	
	private PagamentoId id;
	private AtendimentoId atendimentoId;
	private BigDecimal valorTotal;
	

	private StatusPagamento statusPagamento;
	private FormaPagamento formaPagamento;
	public Pagamento(PagamentoId id, AtendimentoId atendimentoId, BigDecimal valorTotal, StatusPagamento statusPagamento,
			FormaPagamento formaPagamento) {
		
		if (valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
			throw new DomainException("Valor Total Nao Pode Ser Igual ou Menor Que $0.00");
		}
		this.id = id;
		this.atendimentoId = atendimentoId;
		this.valorTotal = valorTotal;
		this.statusPagamento = statusPagamento;
		this.formaPagamento = formaPagamento;
	}
	
	public Pagamento(AtendimentoId id ,BigDecimal valorTotal ,FormaPagamento formaPagamento) {
		this(new PagamentoId(),id,valorTotal ,StatusPagamento.PENDENTE,formaPagamento);
	}

	public PagamentoId getId() {
		return id;
	}

	public void setId(PagamentoId id) {
		this.id = id;
	}

	public AtendimentoId getAtendimentoId() {
		return atendimentoId;
	}

	public void setAtendimentoId(AtendimentoId atendimentoId) {
		this.atendimentoId = atendimentoId;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(BigDecimal valorTotal) {
		this.valorTotal = valorTotal;
	}

	public StatusPagamento getStatusPagamento() {
		return statusPagamento;
	}

	public void setStatusPagamento(StatusPagamento statusPagamento) {
		this.statusPagamento = statusPagamento;
	}

	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}

	public void setFormaPagamento(FormaPagamento formaPagamento) {
		this.formaPagamento = formaPagamento;
	}
	
	public void confirma(FormaPagamento formaPagamento) {
		if (formaPagamento ==null || formaPagamento==FormaPagamento.PENDENTE ) throw new DomainException("Necessario Informa A forma de pagamento");

		
		 this.statusPagamento=StatusPagamento.PAGO;
		 this.formaPagamento=formaPagamento;
	}
	
	
}
