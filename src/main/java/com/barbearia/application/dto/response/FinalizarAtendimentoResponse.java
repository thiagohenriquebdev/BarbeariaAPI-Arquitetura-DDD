package com.barbearia.application.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusPagamento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.fasterxml.jackson.annotation.JsonFormat;

public record FinalizarAtendimentoResponse (UUID atendimento,String nomeCliente,	

		@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
		Instant dataChegada,
		@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
		Instant inicioAtendimento,
		@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
		Instant terminioAtendimento,
		StatusPagamento statusPagamento,
		FormaPagamento formaPagamento,
		BigDecimal valorTotal){
			
	public static FinalizarAtendimentoResponse from(Atendimento atendimento , Pagamento pagamento,Cliente cliente) {
		
		return new FinalizarAtendimentoResponse(atendimento.getId().id(),
				cliente.getNome(),
				atendimento.getDataChegada(),
				atendimento.getDataAtendimento(),
				atendimento.getTerminioAtendimento(),
				pagamento.getStatusPagamento(),
				pagamento.getFormaPagamento(),
				pagamento.getValorTotal());
	}

}
