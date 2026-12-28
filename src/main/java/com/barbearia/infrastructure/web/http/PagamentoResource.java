package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.PagamentoResponse;
import com.barbearia.application.usecase.pagamento.BuscarPagamentoFinalizado;
import com.barbearia.application.usecase.pagamento.FinalizarAtendimento;
import com.barbearia.application.usecase.pagamento.ListarTodosPagamentos;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("atendimento/finalizar")
public class PagamentoResource {
	
	private final FinalizarAtendimento finalizarAtendimento;
	private final BuscarPagamentoFinalizado buscarPagamentoFinalizado;
	private final ListarTodosPagamentos listarTodosPagamentos;
	
	public PagamentoResource(FinalizarAtendimento finalizarAtendimento,
			BuscarPagamentoFinalizado buscarPagamentoFinalizado, ListarTodosPagamentos listarTodosPagamentos) {
		super();
		this.finalizarAtendimento = finalizarAtendimento;
		this.buscarPagamentoFinalizado = buscarPagamentoFinalizado;
		this.listarTodosPagamentos = listarTodosPagamentos;
	}

	@GetMapping
	public ResponseEntity<List<PagamentoResponse>> listar() {
		return ResponseEntity.status(HttpStatus.OK).body(listarTodosPagamentos.listar());
	}

	@GetMapping ("/{id}")
	public ResponseEntity<PagamentoResponse> buscar (@Valid @PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarPagamentoFinalizado.buscar(id));
	}
	
	@PostMapping
	public ResponseEntity<PagamentoResponse> finalizar(@Valid @RequestBody PagamentoRequest pagamentoRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(finalizarAtendimento.finalizar(pagamentoRequest));	
	}

}
