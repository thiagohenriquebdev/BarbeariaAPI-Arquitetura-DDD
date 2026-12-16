package com.barbearia.application.usecase.cliente;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.dto.response.ClienteResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.repository.ClienteRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AlterarCliente {

	private final ClienteRepository clienteRepository;

	public AlterarCliente(ClienteRepository clienteRepository) {
		super();
		this.clienteRepository = clienteRepository;
	}
	
	@Transactional
	public ClienteResponse alterar(UUID id, ClienteRequest obj) {
		
		Cliente cliente=clienteRepository.findById(new ClienteId(id))
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado")); 
		
		cliente.alterarNome(obj.nome());
		
		clienteRepository.salvar(cliente);
		
		return ClienteResponse.from(cliente);
		
	}
}
