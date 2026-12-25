package com.barbearia.infrastructure.entity;

import java.math.BigDecimal;
import java.util.UUID;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusPagamento;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "pagamento")
public class PagamentoEntity {
	
	@Id
	private UUID id;
	
	@OneToOne
	@JoinColumn(name = "atendimento_id" , unique=true)
	private AtendimentoEntity atendimento;
	private BigDecimal valorTotal;
	
	@Enumerated(EnumType.STRING)
	private StatusPagamento statusPagamento;
	@Enumerated(EnumType.STRING)
	private FormaPagamento formaPagamento;
	
	protected PagamentoEntity() {
	}

	public PagamentoEntity(UUID id, AtendimentoEntity atendimento, BigDecimal valorTotal, StatusPagamento statusPagamento,
			FormaPagamento formaPagamento) {
		this.id = id;
		this.atendimento = atendimento;
		this.valorTotal = valorTotal;
		this.statusPagamento = statusPagamento;
		this.formaPagamento = formaPagamento;
	}

	public UUID getId() {
		return id;
	}

	public AtendimentoEntity getAtendimento() {
		return atendimento;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public StatusPagamento getStatusPagamento() {
		return statusPagamento;
	}

	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}
	
}
