package com.barbearia.repository.cliente;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.infrastructure.mapper.ClienteMapper;
import com.barbearia.infrastructure.repository.cliente.ClienteRepositoryEmpl;

import jakarta.persistence.EntityManager;

@DataJpaTest
@Import({ ClienteRepositoryEmpl.class, ClienteMapper.class })
public class ClienteRepositoryTest {

	@Autowired
	EntityManager entityManager;

	@Autowired
	ClienteRepository clienteRepository;

	@Test
	@DisplayName("ID Criado e Nome Criado Com Sucesso!")
	void buscarCliente() {

		Cliente salvo = clienteRepository.salvar(new Cliente("Thiago"));

		entityManager.flush();
		entityManager.clear();

		Optional<Cliente> result = this.clienteRepository.findById(salvo.getId());

		assertThat(result).isPresent();
		assertThat(result.get().getNome()).isEqualTo("Thiago");

	}

	@Test
	@DisplayName("Deve Apagar O Cliente")
	void deveExcluirCliente() {

		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		entityManager.flush();
		entityManager.clear();

		assertThat(clienteRepository.findById(cliente.getId())).isPresent();

		clienteRepository.remove(cliente.getId());

		entityManager.flush();
		entityManager.clear();

		Optional<Cliente> result = clienteRepository.findById(cliente.getId());

		assertThat(result).isEmpty();

	}

	@Test
	@DisplayName("Deve Buscar o ID do Cliente")
	void deveBuscarId() {

		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		entityManager.flush();
		entityManager.clear();

		assertThat(clienteRepository.findById(cliente.getId())).isPresent();

	}

}
