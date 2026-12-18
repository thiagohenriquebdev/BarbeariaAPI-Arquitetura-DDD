package com.barbearia.application.usecase.atendimento;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class BuscarAtendimentoAtual {

	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public BuscarAtendimentoAtual(AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	public AtendimentoResponse buscar() {
		
		Atendimento atendimento=atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO)
				.orElseThrow(() -> new ApplicationException("Nenhum Cliente em Atendimento"));
		
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado"));
		
		return AtendimentoResponse.from(atendimento, cliente);
	}
}
