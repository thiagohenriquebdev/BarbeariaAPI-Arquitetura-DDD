package com.barbearia.application.usecase.atendimento;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class ListarAtendimentos {
	
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public ListarAtendimentos(AtendimentoRepository atendimentoRepository,ClienteRepository clienteRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository=clienteRepository;
	}
	
	public List<AtendimentoResponse> listar() {
		
		return atendimentoRepository.findAll()
				.stream()
				.map(atendimento -> {
					Cliente cliente = clienteRepository
							.findById(atendimento.getClienteId())
							.orElseThrow(()-> new ApplicationException("Cliente Não Encontrado"));
					
					return AtendimentoResponse.from(atendimento, cliente);
				})
				.toList();		
	}

}
