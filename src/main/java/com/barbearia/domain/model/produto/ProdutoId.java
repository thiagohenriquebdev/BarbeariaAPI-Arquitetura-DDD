package com.barbearia.domain.model.produto;

import java.util.Objects;
import java.util.UUID;

public record ProdutoId(UUID valor) {

    public ProdutoId {
        Objects.requireNonNull(valor, "ID não pode ser nulo");
    }
	
	public ProdutoId() {
		this(UUID.randomUUID());
	}
}
