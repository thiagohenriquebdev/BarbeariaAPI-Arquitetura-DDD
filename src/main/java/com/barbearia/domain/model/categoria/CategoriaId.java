package com.barbearia.domain.model.categoria;

import java.util.Objects;
import java.util.UUID;


public record CategoriaId(UUID valor) {

    public CategoriaId {
        Objects.requireNonNull(valor, "ID não pode ser nulo");
    }
	
	public CategoriaId() {
		this(UUID.randomUUID());
	}
}
