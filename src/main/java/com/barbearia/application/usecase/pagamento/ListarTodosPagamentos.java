package com.barbearia.application.usecase.pagamento;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.PagamentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;

@Service
public class ListarTodosPagamentos {

	private final PagamentoRepository pagamentoRepository;
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;
	
	public ListarTodosPagamentos(PagamentoRepository pagamentoRepository, AtendimentoRepository atendimentoRepository,
			ClienteRepository clienteRepository) {
		super();
		this.pagamentoRepository = pagamentoRepository;
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}





	public List<PagamentoResponse> listar() {
		
		 return pagamentoRepository.findAll().stream().map(
				 pagamento -> {
					 Atendimento atendimento = atendimentoRepository.findById(pagamento.getAtendimentoId())
							 .orElseThrow(() -> new ApplicationException("Atendimento Não Encontrado"));
					 Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
							 .orElseThrow(() -> new ApplicationException("Cliente Não Encontrado"));
					 
					 return PagamentoResponse.from(atendimento,cliente,pagamento);
				 })
				 .toList();

	}
}
