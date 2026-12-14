package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.atendimento.ItemAtendimentoId;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ItemAtendimentoEntity;
import com.barbearia.infrastructure.entity.ProdutoEntity;

@Component
public class ItemAtendimentoMapper {
	
	
	public ItemAtendimentoEntity toEntity(ItemAtendimento item,AtendimentoEntity atendimento , ProdutoEntity produto) {
		
		ItemAtendimentoEntity entity = new ItemAtendimentoEntity();
		
		entity.setId(item.getId().id());
		entity.setQuantidade(item.getQuantidade());
		entity.setValor(item.getValor_unitario());
		entity.setAtendimento(atendimento);
		entity.setProduto(produto);

		return entity;
	}
	
	public ItemAtendimento toDomain(ItemAtendimentoEntity obj) {
		
		return new ItemAtendimento(
				new ItemAtendimentoId(obj.getId()),
				new ProdutoId(obj.getProduto().getId()),
				obj.getQuantidade(),
				obj.getValor());
				
	}
	

}
