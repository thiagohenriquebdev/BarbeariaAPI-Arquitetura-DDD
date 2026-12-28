package com.barbearia.application.usecase.pagamento;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.PagamentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.pagamento.PagamentoId;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;

@Service
public class BuscarPagamentoFinalizado {
	
	private final PagamentoRepository pagamentoRepository;
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;
	
	public BuscarPagamentoFinalizado(PagamentoRepository pagamentoRepository,
			AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		super();
		this.pagamentoRepository = pagamentoRepository;
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}



	public PagamentoResponse buscar(UUID id) {
		
		Pagamento pagamento = pagamentoRepository.findById(new PagamentoId(id))
		.orElseThrow(() -> new ApplicationException("Pagamento Nao Encontrado"));
		
		Atendimento atendimento = atendimentoRepository.findById(pagamento.getAtendimentoId()).
				orElseThrow(() -> new ApplicationException("Pagamento Nao Encontrado"));
		
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Pagamento Nao Encontrado"));
		
		
		
		return PagamentoResponse.from(atendimento, cliente, pagamento);
		
		
		
		
		
	}

}
