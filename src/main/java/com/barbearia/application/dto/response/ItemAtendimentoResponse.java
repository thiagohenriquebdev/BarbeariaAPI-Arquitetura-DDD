package com.barbearia.application.dto.response;

import java.util.UUID;

import com.barbearia.domain.model.atendimento.ItemAtendimento;

public record ItemAtendimentoResponse (UUID produtoId , int quantidade , double valorUnitario,double subTotal) {

	public static ItemAtendimentoResponse from(ItemAtendimento item) {
		
		return new ItemAtendimentoResponse(
				item.getProdutoId().valor(),
				item.getQuantidade(),
				item.getValorUnitario(),
				item.getSubTotal());
	}
}
