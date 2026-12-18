package com.barbearia.infrastructure.web.http;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.FinalizarAtendimentoResponse;
import com.barbearia.application.usecase.pagamento.FinalizarAtendimento;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("atendimento/finalizar")
public class PagamentoResource {
	
	private final FinalizarAtendimento finalizarAtendimento;

	public PagamentoResource(FinalizarAtendimento finalizarAtendimento) {
		
		this.finalizarAtendimento = finalizarAtendimento;
	}
	
	@PostMapping
	public ResponseEntity<FinalizarAtendimentoResponse> finalizar(@Valid @RequestBody PagamentoRequest pagamentoRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(finalizarAtendimento.finalizar(pagamentoRequest));	
	}

}
