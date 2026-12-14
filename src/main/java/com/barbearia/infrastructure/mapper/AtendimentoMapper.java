package com.barbearia.infrastructure.mapper;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;

@Component
public class AtendimentoMapper {

	private final ItemAtendimentoMapper mapper;
	
	public AtendimentoMapper(ItemAtendimentoMapper mapper) {
		super();
		this.mapper = mapper;
	}

	public AtendimentoEntity toEntity(Atendimento atendimento, ClienteEntity clienteEntity) {

		AtendimentoEntity entity = new AtendimentoEntity();

		entity.setId(atendimento.getId().id());
		entity.setDataChegada(atendimento.getDataChegada());
		entity.setDataAtendimento(atendimento.getDataAtendimento());
		entity.setTerminioAtendimento(atendimento.getTerminioAtendimento());
		entity.setValorTotal(atendimento.getTotal());
		entity.setStatusAtendimento(atendimento.getStatusAtendimento());
		entity.setClienteEntity(clienteEntity);

		return entity;
	}

	public Atendimento toDomain(AtendimentoEntity entity) {
		Atendimento atendimento = new Atendimento(new AtendimentoId(entity.getId()),
				new ClienteId(entity.getClienteEntity().getId()),
				entity.getDataChegada(),
				entity.getDataAtendimento(),
				entity.getTerminioAtendimento(),
				entity.getValorTotal(),
				entity.getStatusAtendimento());
		
				atendimento.setItems(new ArrayList<>(entity.getItem()
						.stream()
						.map(mapper::toDomain)
						.toList()));
						
						return atendimento;
		
	}
	
	

}
