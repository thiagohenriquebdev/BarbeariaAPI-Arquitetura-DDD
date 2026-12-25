package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.pagamento.PagamentoId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.PagamentoEntity;

@Component
public class PagamentoMapper {
	
	public PagamentoEntity toEntity(Pagamento obj,AtendimentoEntity entity) {
		
		return new PagamentoEntity(
				obj.getId().id(),
				entity,
				obj.getValorTotal(),
				obj.getStatusPagamento(),
				obj.getFormaPagamento());
	}
	
	public Pagamento toDomain(PagamentoEntity obj) {
		
		return new Pagamento(
				new PagamentoId(obj.getId())
				,new AtendimentoId(obj.getAtendimento().getId())
				,obj.getValorTotal()
				,obj.getStatusPagamento()
				,obj.getFormaPagamento());
		
	}

}
