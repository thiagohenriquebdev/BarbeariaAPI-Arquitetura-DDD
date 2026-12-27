package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.produto.ProdutoId;

public class ItemAtendimentoTest {

	@Test
	@DisplayName("Nao Deve Cria Uma Lista De Item com quantidade negativa")
	void naoDeveCriaItemNegativo() {



		DomainException erro = assertThrows(DomainException.class,() ->
				new ItemAtendimento(new ProdutoId(), -2 , new BigDecimal("5.00")));
		
		assertThat(erro.getMessage()).isEqualTo("Quantidade não pode ser menor ou igual a 0");

	}
	
	@Test
	@DisplayName("Nao Deve Cria Uma Lista De Item com Valor negativa")
	void naoDeveCriaItemComValorNegativo() {



		DomainException erro = assertThrows(DomainException.class,() ->
				new ItemAtendimento(new ProdutoId(), 5 , new BigDecimal("-5.00")));
		
		assertThat(erro.getMessage()).isEqualTo("Valor não pode ser menor ou igual a 0");

	}

}
