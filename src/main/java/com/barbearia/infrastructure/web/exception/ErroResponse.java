package com.barbearia.infrastructure.web.exception;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonFormat;

public record ErroResponse(
		
		@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")
		 Instant dataHora
		,int status
		,String erro
		,String mensagem
		,String caminho) {

}
