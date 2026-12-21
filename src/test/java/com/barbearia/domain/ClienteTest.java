package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.cliente.Cliente;

public class ClienteTest {
	
	@Test
	@DisplayName("Nome Não Pode Ser Null e String Vazia")
	void nomeNull() {
		
		DomainException erro = assertThrows(DomainException.class, ()-> new Cliente(null));
		
		assertThat(erro.getMessage()).isEqualTo("Nome Não Pode Ser Null e String Vazia");
		
	}
	
	@Test
	@DisplayName("Não Pode Alterar Nome Com Nome Null")
	void alterarNull() {
		
		Cliente cliente = new Cliente("Thiago");
		
		DomainException erro = assertThrows(DomainException.class, ()-> cliente.alterarNome(null));
		
		assertThat(erro.getMessage()).isEqualTo("Não Pode Alterar Nome Com Nome Null");
		
	}


}
