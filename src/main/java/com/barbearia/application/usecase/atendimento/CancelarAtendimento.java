package com.barbearia.application.usecase.atendimento;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.repository.AtendimentoRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class CancelarAtendimento {
	
	private final AtendimentoRepository atendimentoRepository;
	

	public CancelarAtendimento(AtendimentoRepository atendimentoRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
	}

	@Transactional
	public void cancelar (UUID  atendimentoId) {
		
		Atendimento atendimento = atendimentoRepository.findById(new AtendimentoId(atendimentoId))
								.orElseThrow(() -> new ApplicationException("Atendimento não encontrado"));

		atendimento.cancelar();
		atendimentoRepository.salvar(atendimento);
	}

}
