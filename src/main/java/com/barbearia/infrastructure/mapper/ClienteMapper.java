package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.infrastructure.entity.ClienteEntity;

@Component
public class ClienteMapper {

	public ClienteEntity toEntity(Cliente cliente) {
		
		return new ClienteEntity(
				cliente.getId().id(),
				cliente.getNome());
			
	}
	
	public Cliente toDomain(ClienteEntity entity) {
		
		return new Cliente(new ClienteId(entity.getId())
				,entity.getNome());
				
		
	}

}
