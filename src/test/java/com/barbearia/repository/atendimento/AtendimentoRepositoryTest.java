package com.barbearia.repository.atendimento;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.infrastructure.mapper.AtendimentoMapper;
import com.barbearia.infrastructure.mapper.ClienteMapper;
import com.barbearia.infrastructure.mapper.ItemAtendimentoMapper;
import com.barbearia.infrastructure.repository.atendimento.AtendimentoRepositoryEmpl;
import com.barbearia.infrastructure.repository.cliente.ClienteRepositoryEmpl;

import jakarta.persistence.EntityManager;

@DataJpaTest
@Import({ AtendimentoRepositoryEmpl.class, AtendimentoMapper.class, ClienteRepositoryEmpl.class, ClienteMapper.class,
		ItemAtendimentoMapper.class })
public class AtendimentoRepositoryTest {

	@Autowired
	EntityManager entityManager;

	@Autowired
	AtendimentoRepository atendimentoRepository;

	@Autowired
	ClienteRepository clienteRepository;

	@Test
	@DisplayName("Deve Criar ID e Salvar Atendimento")
	public void deveCriarAtendimento() {

		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));

		entityManager.flush();
		entityManager.clear();
		
		Optional<Atendimento> result = atendimentoRepository.findById(atendimento.getId());

		assertThat(result).isPresent();
		assertThat(result.get().getDataChegada()).isNotNull();

	}
	
	@Test
	@DisplayName ("Deve Cancelar Atendimento (Cliente Foi Embora)")
	public void deveCancelarAtendimento() {
		
		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));

		entityManager.flush();
		entityManager.clear();
		
		atendimento.cancelar();
		
		atendimentoRepository.salvar(atendimento);
		
		entityManager.flush();
		entityManager.clear();
		
		Optional<Atendimento> result = atendimentoRepository.findById(atendimento.getId());
		
		assertThat(result).isPresent();
		assertThat(result.get().getDataChegada()).isNotNull();
		assertThat(result.get().getStatusAtendimento()).isEqualTo(StatusAtendimento.CANCELADO);
		
	}

	@Test
	@DisplayName("Deve Apagar o Atendimento(Cadastro errado)")
	public void deveApagarAtendimento() {

		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));

		entityManager.flush();
		entityManager.clear();

		atendimento.excluirAtendimento();

		atendimentoRepository.remove(atendimento.getId());

		entityManager.flush();
		entityManager.clear();

		Optional<Atendimento> result = atendimentoRepository.findById(atendimento.getId());

		assertThat(result).isEmpty();
	}
	
	@Test
	@DisplayName("Deve Iniciar o Atendimento")
	public void deveIniciarAtendimento() {
		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));

		entityManager.flush();
		entityManager.clear();
		
		atendimento.iniciarAtendimento();
		
		atendimentoRepository.salvar(atendimento);
		
		entityManager.flush();
		entityManager.clear();
		
		Optional<Atendimento> result = atendimentoRepository.findById(atendimento.getId());
		
		assertThat(result).isPresent();
		assertThat(result.get().getDataChegada()).isNotNull();
		assertThat(result.get().getDataAtendimento()).isNotNull();
		
	}
	
	@Test
	@DisplayName("Deve Finalizar o Atendimento")
	public void deveFinalizarAtendimento() {
		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));

		entityManager.flush();
		entityManager.clear();
		
		atendimento.iniciarAtendimento();
		
		atendimentoRepository.salvar(atendimento);
		
		entityManager.flush();
		entityManager.clear();
		
		atendimento.finalizar();
		
		atendimentoRepository.salvar(atendimento);
		
		entityManager.flush();
		entityManager.clear();
		
		Optional<Atendimento> result = atendimentoRepository.findById(atendimento.getId());
		
		assertThat(result).isPresent();
		assertThat(result.get().getDataChegada()).isNotNull();
		assertThat(result.get().getDataAtendimento()).isNotNull();
		assertThat(result.get().getTerminioAtendimento()).isNotNull();
		
	}
	
	

}
