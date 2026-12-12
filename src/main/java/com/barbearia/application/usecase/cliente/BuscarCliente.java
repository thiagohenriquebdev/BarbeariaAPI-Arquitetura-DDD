package com.barbearia.application.usecase.cliente;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.ClienteResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.repository.ClienteRepository;


@Service
public class BuscarCliente {
	
	private final ClienteRepository clienteRepository;

	public BuscarCliente(ClienteRepository clienteRepository) {
		super();
		this.clienteRepository = clienteRepository;
	}
	
	public ClienteResponse buscar(UUID id) {
		
		Cliente cliente = clienteRepository.findById(new ClienteId(id))
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado"));
		
		return ClienteResponse.from(cliente);
	}
}
