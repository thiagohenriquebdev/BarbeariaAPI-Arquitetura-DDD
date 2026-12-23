package com.barbearia.application.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

import com.barbearia.domain.model.atendimento.ItemAtendimento;

public record ItemAtendimentoResponse (UUID id,UUID produtoId , int quantidade , BigDecimal valorUnitario,BigDecimal subTotal) {

	public static ItemAtendimentoResponse from(ItemAtendimento item) {
		
		return new ItemAtendimentoResponse(item.getId().id(),
				item.getProdutoId().valor(),
				item.getQuantidade(),
				item.getValorUnitario(),
				item.getSubTotal());
	}
}
