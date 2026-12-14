package com.barbearia.domain.model.atendimento;

import java.util.Objects;
import java.util.UUID;

public record ItemAtendimentoId(UUID id) {
	
	public ItemAtendimentoId {
		Objects.requireNonNull(id , "ID Invalido");
	}
	
	public ItemAtendimentoId () {
		this(UUID.randomUUID());
	}

}
