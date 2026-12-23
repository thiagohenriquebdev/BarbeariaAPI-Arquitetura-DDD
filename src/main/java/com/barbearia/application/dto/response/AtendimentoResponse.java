package com.barbearia.application.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.fasterxml.jackson.annotation.JsonFormat;

public record AtendimentoResponse(UUID id,String nomeCliente,	

@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant dataChegada,
@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant inicioAtendimento,
@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant terminioAtendimento,

StatusAtendimento status,

List<ItemAtendimentoResponse>itens,

BigDecimal valorTotal)


{
	
	public static AtendimentoResponse from(Atendimento atendimento , Cliente cliente) {
		return new AtendimentoResponse(
				atendimento.getId().id()
				,cliente.getNome()
				,atendimento.getDataChegada()
				,atendimento.getDataAtendimento()
				,atendimento.getTerminioAtendimento()
				,atendimento.getStatusAtendimento()
				,atendimento.getItems().stream().map(ItemAtendimentoResponse::from).toList()
				,atendimento.getTotal());
	}
}
