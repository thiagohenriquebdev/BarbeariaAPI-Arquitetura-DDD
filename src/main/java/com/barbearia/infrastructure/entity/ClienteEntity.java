package com.barbearia.infrastructure.entity;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "cliente")
public class ClienteEntity {
	
	@Id
	private UUID id;
	
	@Column (nullable = false)
	private String nome;
	
	@OneToMany (mappedBy = "cliente")
	private List<AtendimentoEntity> atendimento = new ArrayList<>();
	
	public ClienteEntity() {	
	}

	public ClienteEntity(UUID id, String nome, List<AtendimentoEntity> atendimento) {
		this.id = id;
		this.nome = nome;
		this.atendimento = atendimento;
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

	public List<AtendimentoEntity> getAtendimento() {
		return atendimento;
	}

	public void setAtendimento(List<AtendimentoEntity> atendimento) {
		this.atendimento = atendimento;
	}

	
	
}
