package com.barbearia.application.usecase.atendimento;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ExcluirAtendimento {
	
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	
	
	public ExcluirAtendimento(AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public void excluir(UUID id) {
		
		Atendimento atendimento = atendimentoRepository.findById(new AtendimentoId(id))
				.orElseThrow(() -> new ApplicationException("Atendimento Não Encontrado"));
		
		atendimento.excluirAtendimento();
		
		atendimentoRepository.remove(atendimento.getId());
		clienteRepository.remove(atendimento.getClienteId());
	}

}
