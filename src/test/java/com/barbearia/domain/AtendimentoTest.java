package com.barbearia.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.produto.Produto;

public class AtendimentoTest {

	@Test
	@DisplayName("Para Iniciar Um Atendimento , Deve Existir um cliente .")
	void clienteNull() {

		DomainException erro = assertThrows(DomainException.class, () -> new Atendimento(new AtendimentoId(), null,
				Instant.now(), null, null, null, StatusAtendimento.AGUARDANDO_FILA, new ArrayList<>()));

		assertThat(erro.getMessage()).isEqualTo("Para Iniciar Um Atendimento , Deve Existir um cliente .");

	}

	@Test
	@DisplayName("Deve Chamar o Proximo Cliente")
	void deveIniciarAtendimento() {

		Atendimento atendimento = new Atendimento(new ClienteId());

		atendimento.iniciarAtendimento();

		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO);
		assertThat(atendimento.getDataAtendimento()).isNotNull();
	}

	@Test
	@DisplayName("Deve  Adicionar Produto ao Atendimento")
	void deveAdicionarProduto() {

		Atendimento atendimento = new Atendimento(new ClienteId());

		Produto produto = new Produto("Coca-Cola", new BigDecimal("5.0"), 2, new CategoriaId());

		atendimento.iniciarAtendimento();
		atendimento.adicionarProduto(produto.getId(), 1, produto.getValor());

		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO);
		assertThat(atendimento.getTotal()).isEqualTo("5.0");
		assertThat(atendimento.getItems()).hasSize(1);
	}

	@Test
	@DisplayName ("Deve Remover Produto do Atendimento")
	void deveRemoverProduto() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());
		
		Produto produto = new Produto("Coca-Cola",new BigDecimal("5.0"), 2, new CategoriaId());
		
		atendimento.iniciarAtendimento();
		atendimento.adicionarProduto(produto.getId(),2,produto.getValor());
		
		ItemAtendimento item = atendimento.getItems().get(0);
		
		atendimento.removerItem(item.getId());

		
		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO);
		assertThat(atendimento.getItems()).isEmpty();

	}

	@Test
	@DisplayName("Deve Finalizar Atendimento")
	void deveFinalizarAtendimento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());

		

		atendimento.iniciarAtendimento();
		atendimento.finalizar();
		
		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.ATENDIMENTO_FINALIZADO);
		assertThat(atendimento.getTerminioAtendimento()).isNotNull();
	}
	
	@Test
	@DisplayName("Deve Cancelar Atendimento")
	void deveCancelarAtendimento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());

		atendimento.cancelar();
		
		assertThat(atendimento.getStatusAtendimento()).isEqualTo(StatusAtendimento.CANCELADO);
	}
	
	@Test
	@DisplayName("Nao Deve Cancelar um Cliente Com Produto Consumido")
	void naoDeveCancelarAtendimento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());
		
		Produto produto = new Produto("Coca-Cola",new BigDecimal("5.0"), 2, new CategoriaId());
		
		atendimento.adicionarProduto(produto.getId(), 1, produto.getValor());
		
		DomainException erro = assertThrows(DomainException.class,() -> atendimento.cancelar());
		
		assertThat(erro.getMessage()).isEqualTo("So Pode Cancelar Clientes Que Não Contem Produtos Consumidos!");
		
	}
	
	@Test
	@DisplayName("E Possivel Excluir Atendimento Somente sem Produtos Adicionados.")
	void naoDeveExcluirAtendimento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());
		
		Produto produto = new Produto("Coca-Cola",new BigDecimal("5.0"), 2, new CategoriaId());
		
		atendimento.adicionarProduto(produto.getId(), 1, produto.getValor());
		
		DomainException erro = assertThrows(DomainException.class,() -> atendimento.excluirAtendimento());
		
		assertThat(erro.getMessage()).isEqualTo("E Possivel Excluir Atendimento Somente sem Produtos Adicionados.");
		
	}
	
	@Test
	@DisplayName("Nao Deve Finalizar Atendimento Sem Passar Por Atendimento")
	void naoDeveFinalizarAtendimento() {
		
		Atendimento atendimento = new Atendimento(new ClienteId());
		
		
		DomainException erro = assertThrows(DomainException.class,() -> atendimento.finalizar());
		
		assertThat(erro.getMessage()).isEqualTo("So e Possivel Finalizar Atendimento em Andamento");
		
	}

}
