package com.barbearia.application.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AdicionarProdutoRequest (
		
		@NotNull (message = "Produto é Obrigatorio")
		UUID produtoId ,
		
		@Positive (message = "Quantidade tem que ser maior que 0")
		int quantidade){

}
