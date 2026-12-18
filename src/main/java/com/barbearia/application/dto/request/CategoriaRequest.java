package com.barbearia.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
		
		@NotBlank (message = "Nome é Obrigatorio.")
		String nome) {

}
