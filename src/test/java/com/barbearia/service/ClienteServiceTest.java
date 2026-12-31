package com.barbearia.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.cliente.CadastrarCliente;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;


@ExtendWith (MockitoExtension.class)
public class ClienteServiceTest {
	
	@Mock
	private ClienteRepository clienteRepository;
	
	@Mock
	private AtendimentoRepository atendimentoRepository;
	
	@InjectMocks
	private CadastrarCliente cadastrarCliente;

	@Test
	public void createCliente() {
			
		Cliente cliente =new Cliente("Thiago");
		Atendimento atendimento = new Atendimento(cliente.getId());
		
		when(clienteRepository.salvar(any(Cliente.class))).thenReturn(cliente);
		when(atendimentoRepository.salvar(any(Atendimento.class))).thenReturn(atendimento);
		
		AtendimentoResponse response = cadastrarCliente.salvar(new ClienteRequest("Thiago"));
		
		assertThat(response.nomeCliente()).isEqualTo("Thiago");	
		assertThat(response.dataChegada()).isNotNull();
		verify(clienteRepository).salvar(any(Cliente.class));
		verify(atendimentoRepository).salvar(any(Atendimento.class));

		
	}

}
