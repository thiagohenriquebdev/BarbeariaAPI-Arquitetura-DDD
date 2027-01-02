package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusPagamento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.produto.Produto;

public class PagamentoTest {
	
	
	@Test
	@DisplayName ("Deve Alterar Forma de Pagamento e Status De Pagamento")
	void deveAlterarPagamento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());
		
		atendimento.iniciarAtendimento();
		
		Categoria categoria = new Categoria("Bebidas");
		
		Produto produto = new Produto("Coca-Cola", new BigDecimal("5.00"), 2, categoria.getId());
		
		
		atendimento.adicionarProduto(produto.getId(),2,produto.getValor());
		
		
		atendimento.finalizar();
		
		Pagamento pagamento = new Pagamento(atendimento.getId(),atendimento.getTotal(),FormaPagamento.PIX);

		
		pagamento.confirma(pagamento.getFormaPagamento());
		
		assertThat(pagamento.getStatusPagamento()).isEqualTo(StatusPagamento.PAGO);
		assertThat(pagamento.getFormaPagamento()).isEqualTo(FormaPagamento.PIX);
	}
	
	@Test
	@DisplayName ("Necessario Informa A forma de pagamento")
	void formaPagamentoNull() {
		
		
		Pagamento pagamento = new Pagamento(new AtendimentoId(),new BigDecimal("5.00"),FormaPagamento.PENDENTE);

				
		DomainException erro = assertThrows(DomainException.class , ()->  pagamento.confirma(null));
		
		
		assertThat(erro.getMessage()).isEqualTo("Necessario Informa A forma de pagamento");
	}
	
	@Test
	@DisplayName ("Não Deve Finalizar Pagamento")
	void naoDeveFinalizarAtendimento() {
		
		
		Pagamento pagamento = new Pagamento(new AtendimentoId(),new BigDecimal("5.00"),FormaPagamento.PIX);

				
		DomainException erro = assertThrows(DomainException.class , ()->  pagamento.confirma(FormaPagamento.PENDENTE));
		
		
		assertThat(erro.getMessage()).isEqualTo("Necessario Informa A forma de pagamento");
	}
	
	@Test
	@DisplayName ("Pagamento ja foi confirmado")
	void naoDeveConfirmaPagamento() {
		Pagamento pagamento = new Pagamento(new AtendimentoId(),new BigDecimal("5.00"),FormaPagamento.PIX);
		
		pagamento.confirma(pagamento.getFormaPagamento());
		
		DomainException erro = assertThrows(DomainException.class, () -> pagamento.confirma(pagamento.getFormaPagamento()));
		
		assertThat(erro.getMessage()).isEqualTo("Pagamento ja foi Confirmado");
		
	}
	
	

}
