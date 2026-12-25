package com.barbearia.infrastructure.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.barbearia.domain.enums.StatusAtendimento;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table (name = "atendimento")
public class AtendimentoEntity {

	@Id
	private UUID id;
	
	
	private Instant dataChegada;
	private Instant dataAtendimento;
	private Instant terminioAtendimento;
	private BigDecimal valorTotal;
	
	@Enumerated(EnumType.STRING)
	private StatusAtendimento statusAtendimento;
	
	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private ClienteEntity cliente;
	
	@OneToMany(mappedBy = "atendimento" , cascade = CascadeType.ALL , orphanRemoval = true)
	private List<ItemAtendimentoEntity> item = new ArrayList<>();
	
	protected AtendimentoEntity() {
	}

	public AtendimentoEntity(UUID id, Instant dataChegada, Instant dataAtendimento, Instant terminioAtendimento,
			BigDecimal valorTotal, StatusAtendimento statusAtendimento, ClienteEntity cliente) {
		super();
		this.id = id;
		this.dataChegada = dataChegada;
		this.dataAtendimento = dataAtendimento;
		this.terminioAtendimento = terminioAtendimento;
		this.valorTotal = valorTotal;
		this.statusAtendimento = statusAtendimento;
		this.cliente = cliente;
	}

	public UUID getId() {
		return id;
	}

	public Instant getDataChegada() {
		return dataChegada;
	}

	public Instant getDataAtendimento() {
		return dataAtendimento;
	}

	public Instant getTerminioAtendimento() {
		return terminioAtendimento;
	}

	public BigDecimal getValorTotal() {
		return valorTotal;
	}

	public StatusAtendimento getStatusAtendimento() {
		return statusAtendimento;
	}

	public ClienteEntity getCliente() {
		return cliente;
	}

	public List<ItemAtendimentoEntity> getItem() {
		return item;
	}

	
	
	
}