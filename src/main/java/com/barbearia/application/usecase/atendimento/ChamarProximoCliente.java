package com.barbearia.application.usecase.atendimento;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;


@Service
public class ChamarProximoCliente {

	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;
	
	public ChamarProximoCliente(AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	// Chama o proximo Cliente Pelo Parametro , AGUARDANDO_FILA + Chegou 1 na fila !!
	@Transactional
	public AtendimentoResponse chamar() {
		
		if (atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO)
				.isPresent()) {
			throw new DomainException("Ja Existe um Atendimento em Andamento Finalize Primeiro Pra Depois Chamar o Proximo");
		}	
		
		Atendimento atendimento =atendimentoRepository.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.AGUARDANDO_FILA)
				.orElseThrow(() -> new ApplicationException ("Nenhum Cliente na Fila"));
		
		atendimento.iniciarAtendimento();	
		
		
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado")); 
		
		 Atendimento entidade =atendimentoRepository.salvar(atendimento);
		 		
		 	return  AtendimentoResponse.from(entidade, cliente); 
		 
	}
}


