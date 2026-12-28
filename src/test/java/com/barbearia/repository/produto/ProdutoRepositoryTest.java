package com.barbearia.repository.produto;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;
import com.barbearia.infrastructure.mapper.CategoriaMapper;
import com.barbearia.infrastructure.mapper.ProdutoMapper;
import com.barbearia.infrastructure.repository.categoria.CategoriaRepositoryEmpl;
import com.barbearia.infrastructure.repository.produto.ProdutoRepositoryEmpl;

@DataJpaTest
@Import({ ProdutoRepositoryEmpl.class, ProdutoMapper.class, CategoriaRepositoryEmpl.class, CategoriaMapper.class })
public class ProdutoRepositoryTest {

	@Autowired
	TestEntityManager entityManager;

	@Autowired
	ProdutoRepository produtoRepository;

	@Autowired
	CategoriaRepository categoriaRepository;

	@Test
	@DisplayName("Produto e ID Criado Com Sucesso")
	public void criarProduto() {

		Categoria categoria = categoriaRepository.salvar(new Categoria("Bebidas"));

		Produto produto = produtoRepository.salvar(new Produto("Coca-Cola", new BigDecimal(8), 5, categoria.getId()));

		entityManager.flush();
		entityManager.clear();

		Optional<Produto> result = this.produtoRepository.findById(produto.getId());

		assertThat(result).isPresent();
		assertThat(result.get().getNome()).isEqualTo("Coca-Cola");
		assertThat(result.get().getValor()).isEqualByComparingTo("8.00");
		assertThat(result.get().getQuantidade()).isEqualTo(5);
		assertThat(result.get().getCategoriaId()).isEqualTo(categoria.getId());

	}

	@Test
	@DisplayName("Deve deletar o produto")
	public void removeProduto() {

		
		Categoria categoria = categoriaRepository.salvar(new Categoria("Bebidas"));

		Produto produto = produtoRepository.salvar(new Produto("Coca-Cola", new BigDecimal(8), 5, categoria.getId()));

		
		entityManager.flush();
		entityManager.clear();
		
		assertThat(produtoRepository.findById(produto.getId())).isPresent();
		
		
		produtoRepository.excluir(produto.getId());

		
		entityManager.flush();
		entityManager.clear();	
		
		Optional<Produto> result = produtoRepository.findById(produto.getId());
		
		assertThat(result).isEmpty();					
	}
	
	@Test
	@DisplayName ("Deve Buscar O ID Do Produto")
	void deveRetornaId() {
		
		Categoria categoria = categoriaRepository.salvar(new Categoria("Bebidas"));

		Produto produto = produtoRepository.salvar(new Produto("Coca-Cola", new BigDecimal(8), 5, categoria.getId()));

		
		entityManager.flush();
		entityManager.clear();
		
		assertThat(produtoRepository.findById(produto.getId())).isPresent();
		
	}

}
