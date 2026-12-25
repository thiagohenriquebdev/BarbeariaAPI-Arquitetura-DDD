package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.Instant;
import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;

public class AtendimentoTest {
	
	@Test
	@DisplayName ("Para Iniciar Um Atendimento , Deve Existir um cliente .")
	void clienteNull() {
		
		DomainException erro = assertThrows(DomainException.class, () -> 
		new Atendimento(new AtendimentoId(),
				null,
				Instant.now(), null, null, null, StatusAtendimento.AGUARDANDO_FILA , new ArrayList<>()));
		
		assertThat(erro.getMessage()).isEqualTo("Para Iniciar Um Atendimento , Deve Existir um cliente .");
		
	}
}
