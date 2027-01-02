package com.barbearia.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.barbearia.application.dto.request.AdicionarProdutoRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.atendimento.AdicionarProdutoAoAtendimento;
import com.barbearia.application.usecase.atendimento.CancelarAtendimento;
import com.barbearia.application.usecase.atendimento.ChamarProximoCliente;
import com.barbearia.application.usecase.atendimento.ExcluirAtendimento;
import com.barbearia.application.usecase.atendimento.RemoverProdutoAtendimento;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.ProdutoRepository;

@ExtendWith(MockitoExtension.class)
public class AtendimentoServiceTest {

	@Mock
	AtendimentoRepository atendimentoRepository;

	@Mock
	ClienteRepository clienteRepository;

	@Mock
	ProdutoRepository produtoRepository;

	@Mock
	CategoriaRepository categoriaRepository;

	@InjectMocks
	ChamarProximoCliente chamarProximoCliente;

	@InjectMocks
	CancelarAtendimento cancelarAtendimento;

	@InjectMocks
	AdicionarProdutoAoAtendimento adicionarProdutoAoAtendimento;

	@InjectMocks
	RemoverProdutoAtendimento removerProdutoAtendimento;

	@InjectMocks
	ExcluirAtendimento excluirAtendimento;

	@Test
	@DisplayName("Deve Chamar o proximo Cliente")
	public void deveChamarProximoCliente() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		when(atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO))
				.thenReturn(Optional.empty());

		when(atendimentoRepository.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.AGUARDANDO_FILA))
				.thenReturn(Optional.of(atendimento));

		when(clienteRepository.findById(cliente.getId())).thenReturn(Optional.of(cliente));

		when(atendimentoRepository.salvar(any(Atendimento.class))).thenReturn(atendimento);

		AtendimentoResponse response = chamarProximoCliente.chamar();

		assertThat(response.nomeCliente()).isEqualTo("Thiago");
		assertThat(response.status()).isEqualTo(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO);
		assertThat(response.inicioAtendimento()).isNotNull();
		verify(atendimentoRepository).salvar(any(Atendimento.class));

	}

	@Test
	@DisplayName("Nao Deve Chamar Proximo")
	public void naoDeveChamarProximo() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		atendimento.iniciarAtendimento();

		when(atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO))
				.thenReturn(Optional.of(atendimento));

		DomainException erro = assertThrows(DomainException.class, () -> chamarProximoCliente.chamar());

		assertThat(erro.getMessage())
				.isEqualTo("Ja Existe um Atendimento em Andamento Finalize Primeiro Pra Depois Chamar o Proximo");
		verify(atendimentoRepository, never()).salvar(any());

	}

	@Test
	@DisplayName("Deve Cancelar o Atendimento")
	public void deveCancelar() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		when(atendimentoRepository.findById(atendimento.getId())).thenReturn(Optional.of(atendimento));

		cancelarAtendimento.cancelar(atendimento.getId().id());

		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.CANCELADO);
		verify(atendimentoRepository).salvar(any(Atendimento.class));
	}

	@Test
	@DisplayName("Deve Adicionar Produto no  Atendimento")
	public void deveAdicionarProduto() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		Categoria categoria = new Categoria("Bebidas");

		Produto produto = new Produto("Coca-Cola", new BigDecimal("8.0"), 2, categoria.getId());

		when(clienteRepository.findById(cliente.getId())).thenReturn(Optional.of(cliente));

		when(produtoRepository.findById(produto.getId())).thenReturn(Optional.of(produto));

		when(produtoRepository.salvar(any(Produto.class))).thenReturn(produto);

		when(atendimentoRepository.findById(atendimento.getId())).thenReturn(Optional.of(atendimento));

		when(atendimentoRepository.salvar(any(Atendimento.class))).thenReturn(atendimento);

		AtendimentoResponse response = adicionarProdutoAoAtendimento.adicionar(atendimento.getId().id(),
				new AdicionarProdutoRequest(produto.getId().valor(), 2));

		assertThat(response.valorTotal()).isEqualByComparingTo("16.0");
		assertThat(response.nomeCliente()).isEqualTo("Thiago");
		assertThat(produto.getQuantidade()).isEqualTo(0);
		verify(atendimentoRepository).salvar(any(Atendimento.class));
		verify(produtoRepository).salvar(any(Produto.class));
	}

	@Test
	@DisplayName ("Quantidade insuficiente")
	void naoTemQuantidade() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		Categoria categoria = new Categoria("Bebidas");

		Produto produto = new Produto("Coca-Cola", new BigDecimal("8.0"), 2, categoria.getId());

		when(produtoRepository.findById(produto.getId())).thenReturn(Optional.of(produto));

		when(atendimentoRepository.findById(atendimento.getId())).thenReturn(Optional.of(atendimento));


		DomainException erro = assertThrows(DomainException.class,
				() -> 
		adicionarProdutoAoAtendimento.adicionar(atendimento.getId().id(),new AdicionarProdutoRequest(produto.getId().valor(), 8)));
		
		assertThat(erro.getMessage()).isEqualTo("Quantidade insuficiente");
		verify(produtoRepository , never()).salvar(any());
		verify(atendimentoRepository , never()).salvar(any());
		
	}

	@Test
	@DisplayName("Deve Remover o Produto no  Atendimento")
	public void deveRemoverProduto() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		Categoria categoria = new Categoria("Bebidas");

		Produto produto = new Produto("Coca-Cola", new BigDecimal("8.0"), 2, categoria.getId());

		when(clienteRepository.findById(cliente.getId())).thenReturn(Optional.of(cliente));

		when(produtoRepository.findById(produto.getId())).thenReturn(Optional.of(produto));

		when(produtoRepository.salvar(any(Produto.class))).thenReturn(produto);

		when(atendimentoRepository.findById(atendimento.getId())).thenReturn(Optional.of(atendimento));

		when(atendimentoRepository.salvar(any(Atendimento.class))).thenReturn(atendimento);

		atendimento.adicionarProduto(produto.getId(), 2, produto.getValor());

		ItemAtendimento item = atendimento.getItems().get(0);

		AtendimentoResponse response = removerProdutoAtendimento.removerProduto(atendimento.getId().id(),
				item.getId().id());

		assertThat(response.itens()).isEmpty();
		assertThat(produto.getQuantidade()).isEqualTo(4);
		verify(atendimentoRepository).salvar(any(Atendimento.class));
		verify(produtoRepository).salvar(any(Produto.class));
	}

	@Test
	@DisplayName("Deve Excluir Atendimento")
	public void deveExcluirAtendimento() {

		Cliente cliente = new Cliente("Thiago");

		Atendimento atendimento = new Atendimento((cliente.getId()));

		when(atendimentoRepository.findById(atendimento.getId())).thenReturn(Optional.of(atendimento));

		excluirAtendimento.excluir(atendimento.getId().id());

		verify(atendimentoRepository).remove(atendimento.getId());
		verify(clienteRepository).remove(cliente.getId());
	}

}
