package com.barbearia.infrastructure.mapper;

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
		
		this.mapper = mapper;
	}

	public AtendimentoEntity toEntity(Atendimento atendimento, ClienteEntity clienteEntity) {

		return new AtendimentoEntity (
				atendimento.getId().id(),
				atendimento.getDataChegada(),
				atendimento.getDataAtendimento(),
				atendimento.getTerminioAtendimento(),
				atendimento.getTotal(),
				atendimento.getStatusAtendimento(),
				clienteEntity);



	}

	public Atendimento toDomain(AtendimentoEntity entity) {
		
		
		return new Atendimento(
				new AtendimentoId(entity.getId()),
				new ClienteId(entity.getCliente().getId()),
				entity.getDataChegada(),
				entity.getDataAtendimento(),
				entity.getTerminioAtendimento(),
				entity.getValorTotal(),
				entity.getStatusAtendimento(),
				entity.getItem().stream().map(mapper::toDomain).toList());

	}
	
	

}
