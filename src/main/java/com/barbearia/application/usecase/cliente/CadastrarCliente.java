package com.barbearia.application.usecase.cliente;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class CadastrarCliente {
	
	private final ClienteRepository clienteRepository;
	private final AtendimentoRepository atendimentoRepository;

	public CadastrarCliente(ClienteRepository clienteRepository,AtendimentoRepository atendimentoRepository) {
		super();
		this.clienteRepository = clienteRepository;
		this.atendimentoRepository=atendimentoRepository;
	}
	
	@Transactional
	public AtendimentoResponse salvar(ClienteRequest obj) {
		
		Cliente cliente = clienteRepository.salvar(new Cliente(obj.nome()));
		
		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));
		
		return AtendimentoResponse.from(atendimento, cliente);
		

	}

}
