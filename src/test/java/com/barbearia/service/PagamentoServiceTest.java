package com.barbearia.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.PagamentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.application.usecase.pagamento.FinalizarAtendimento;
import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;
@ExtendWith(MockitoExtension.class)
public class PagamentoServiceTest {

	
	@Mock
	PagamentoRepository pagamentoRepository;
	
	@Mock
	ClienteRepository clienteRepository;
	
	@Mock
	AtendimentoRepository atendimentoRepository;
	
	@InjectMocks
	FinalizarAtendimento finalizarAtendimento;
	
	
	@Test
	@DisplayName ("Deve Finalizar Atendimento.")
	public void deveFinalizarAtendimento() {
		
		Cliente cliente = new Cliente ("Thiago");
		
		Atendimento atendimento = new Atendimento(cliente.getId());
		
		when(atendimentoRepository.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO))
		.thenReturn(Optional.of(atendimento));
		
		atendimento.iniciarAtendimento();
		
		when(clienteRepository.findById(cliente.getId())).thenReturn(Optional.of(cliente));
		
		when(atendimentoRepository.salvar(any(Atendimento.class))).thenReturn(atendimento);	

		Pagamento pagamento = new Pagamento(atendimento.getId(),atendimento.getTotal(),FormaPagamento.CARTAO);
		
		when(pagamentoRepository.salvar(any(Pagamento.class))).thenReturn(pagamento);
		
		PagamentoResponse response = finalizarAtendimento.finalizar(new PagamentoRequest(FormaPagamento.CARTAO));

		assertThat(response.formaPagamento()).isEqualTo(FormaPagamento.CARTAO);
		verify(pagamentoRepository).salvar(any(Pagamento.class));
		verify(atendimentoRepository).salvar(any(Atendimento.class));
			
	}
	
	@Test
	@DisplayName ("Nenhum Cliente em Atendimento")
	public void naoDeveFinalizarAtendimento() {

		ApplicationException erro = assertThrows(ApplicationException.class,
				() -> finalizarAtendimento.finalizar(new PagamentoRequest(FormaPagamento.CARTAO)));
		
		assertThat(erro.getMessage()).isEqualTo("Nenhum Cliente em Atendimento");
		verify(atendimentoRepository,never()).salvar(any());
		verify(pagamentoRepository,never()).salvar(any());
		
	}

}
