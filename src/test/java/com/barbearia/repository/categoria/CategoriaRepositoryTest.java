package com.barbearia.repository.categoria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.infrastructure.mapper.CategoriaMapper;
import com.barbearia.infrastructure.repository.categoria.CategoriaRepositoryEmpl;

import jakarta.persistence.EntityManager;

@DataJpaTest
@Import({ CategoriaRepositoryEmpl.class, CategoriaMapper.class })
public class CategoriaRepositoryTest {

	@Autowired
	EntityManager entityManager;

	@Autowired
	CategoriaRepository categoriaRepository;

	@Test
	@DisplayName("Categoria e ID Criado Com Sucesso!")
	public void criarCategoria() {

		Categoria categoria = categoriaRepository.salvar(new Categoria("Utilitarios"));

		entityManager.flush();
		entityManager.clear();

		Optional<Categoria> result = this.categoriaRepository.findById(categoria.getId());

		assertThat(result).isPresent();
		assertThat(result.get().getNome()).isEqualTo("Utilitarios");

	}

	@Test
	@DisplayName("Deve Apagar A Categoria")
	public void deveApagarCategoria() {

		Categoria categoria = categoriaRepository.salvar(new Categoria("Utilitarios"));

		entityManager.flush();
		entityManager.clear();

		categoriaRepository.excluir(categoria.getId());

		entityManager.flush();
		entityManager.clear();

		Optional<Categoria> result = this.categoriaRepository.findById(categoria.getId());

		assertThat(result).isEmpty();

	}

	@Test
	@DisplayName("Deve Buscar Categoria por Id")
	public void deveBuscarId() {
		Categoria categoria = categoriaRepository.salvar(new Categoria("Utilitarios"));

		entityManager.flush();
		entityManager.clear();

		assertThat(categoriaRepository.findById(categoria.getId())).isPresent();

	}

}
