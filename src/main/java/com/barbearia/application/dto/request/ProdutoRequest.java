package com.barbearia.application.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequest(
		
		@NotBlank (message = "Nome é Obrigatorio")
		String nome,
		
		@NotNull (message = "Valor Não Pode Ser Null")
		@Positive (message = "Valor Tem Que Ser Maior Que 0")
		BigDecimal valor,
		
		@Positive (message = "Quantidade Tem Que Ser Maior Que 0")
		int quantidade,
		
		@NotNull (message = "Categoria é Obrigatorio")
		UUID categoriaId) {
	

}
