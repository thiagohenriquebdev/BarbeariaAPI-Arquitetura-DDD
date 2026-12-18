package com.barbearia.application.dto.request;

import com.barbearia.domain.enums.FormaPagamento;

import jakarta.validation.constraints.NotNull;

public record PagamentoRequest (
		
		@NotNull (message = "Forma De Pagamento é Obrigatorio")
		FormaPagamento formaPagamento){

}
