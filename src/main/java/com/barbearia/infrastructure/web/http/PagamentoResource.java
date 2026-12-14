package com.barbearia.infrastructure.web.http;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.FinalizarAtendimentoResponse;
import com.barbearia.application.usecase.pagamento.FinalizarAtendimento;

@RestController
@RequestMapping ("atendimento/finalizar")
public class PagamentoResource {
	
	private final FinalizarAtendimento finalizarAtendimento;

	public PagamentoResource(FinalizarAtendimento finalizarAtendimento) {
		super();
		this.finalizarAtendimento = finalizarAtendimento;
	}
	
	@PutMapping
	public ResponseEntity<FinalizarAtendimentoResponse> finalizar(@RequestBody PagamentoRequest pagamentoRequest) {
		return ResponseEntity.ok().body(finalizarAtendimento.finalizar(pagamentoRequest));	
	}

}
