package com.barbearia.application.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequest(
		
		@NotBlank (message = "Nome é Obrigatorio")
		String nome,
		
		@Positive (message = "Valor Tem Que Ser Maior Que 0")
		double valor,
		
		@Positive (message = "Quantidade Tem Que Ser Maior Que 0")
		int quantidade,
		
		@NotNull (message = "Categoria é Obrigatorio")
		UUID categoriaId) {

}
