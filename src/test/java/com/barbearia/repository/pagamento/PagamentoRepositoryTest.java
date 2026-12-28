package com.barbearia.repository.pagamento;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;
import com.barbearia.domain.repository.ProdutoRepository;
import com.barbearia.infrastructure.mapper.AtendimentoMapper;
import com.barbearia.infrastructure.mapper.CategoriaMapper;
import com.barbearia.infrastructure.mapper.ClienteMapper;
import com.barbearia.infrastructure.mapper.ItemAtendimentoMapper;
import com.barbearia.infrastructure.mapper.PagamentoMapper;
import com.barbearia.infrastructure.mapper.ProdutoMapper;
import com.barbearia.infrastructure.repository.atendimento.AtendimentoRepositoryEmpl;
import com.barbearia.infrastructure.repository.categoria.CategoriaRepositoryEmpl;
import com.barbearia.infrastructure.repository.cliente.ClienteRepositoryEmpl;
import com.barbearia.infrastructure.repository.pagamento.PagamentoRepositoryEmpl;
import com.barbearia.infrastructure.repository.produto.ProdutoRepositoryEmpl;

import jakarta.persistence.EntityManager;

@DataJpaTest
@Import({ PagamentoRepositoryEmpl.class, PagamentoMapper.class,
		AtendimentoRepositoryEmpl.class,AtendimentoMapper.class,
		ClienteRepositoryEmpl.class, ClienteMapper.class,
		CategoriaRepositoryEmpl.class,CategoriaMapper.class,
		ProdutoRepositoryEmpl.class, ProdutoMapper.class,
		ItemAtendimentoMapper.class })

public class PagamentoRepositoryTest {

	@Autowired
	EntityManager entityManager;

	@Autowired
	AtendimentoRepository atendimentoRepository;

	@Autowired
	ClienteRepository clienteRepository;

	@Autowired
	PagamentoRepository pagamentoRepository;
	
	@Autowired
	CategoriaRepository categoriaRepository;
	
	@Autowired
	ProdutoRepository produtoRepository;

	@Test
	@DisplayName("Deve Finalizar Atendimento")
	public void deveFinalizarAtendimento() {

		Cliente cliente = clienteRepository.salvar(new Cliente("Thiago"));

		Atendimento atendimento = atendimentoRepository.salvar(new Atendimento(cliente.getId()));
		
		entityManager.flush();
		entityManager.clear();
		
		atendimento.iniciarAtendimento();
		
		atendimentoRepository.salvar(atendimento);
		
		Categoria categoria = categoriaRepository.salvar(new Categoria("Bebidas"));

		Produto produto = produtoRepository.salvar(new Produto("Coca-Cola", new BigDecimal(8.0), 5, categoria.getId()));
		
		categoriaRepository.salvar(categoria);
		produtoRepository.salvar(produto);
		
		entityManager.flush();
		entityManager.clear();
		
		atendimento.adicionarProduto(produto.getId(),2,produto.getValor());
		
		atendimento.finalizar();
		
		Pagamento pagamento = new Pagamento(atendimento.getId(),atendimento.getTotal(),FormaPagamento.DINHEIRO);
		
		pagamento.confirma(pagamento.getFormaPagamento());

		pagamentoRepository.salvar(pagamento);
		atendimentoRepository.salvar(atendimento);
		produtoRepository.salvar(produto);
		categoriaRepository.salvar(categoria);
		
		entityManager.flush();
		entityManager.clear();
		
		
		Optional<Pagamento> result = pagamentoRepository.findById(pagamento.getId());
		
		assertThat(result).isPresent();
		assertThat(result.get().getValorTotal()).isEqualByComparingTo("16.00");
		assertThat(result.get().getStatusPagamento()).isEqualTo(pagamento.getStatusPagamento());
		assertThat(result.get().getFormaPagamento()).isEqualTo(pagamento.getFormaPagamento());
	}
}
