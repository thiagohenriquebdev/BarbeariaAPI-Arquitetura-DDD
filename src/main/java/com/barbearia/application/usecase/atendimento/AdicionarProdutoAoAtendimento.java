package com.barbearia.application.usecase.atendimento;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.AdicionarProdutoRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.ProdutoRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AdicionarProdutoAoAtendimento {

	private final ProdutoRepository produtoRepository;
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public AdicionarProdutoAoAtendimento(ProdutoRepository produtoRepository, AtendimentoRepository atendimentoRepository,
			ClienteRepository clienteRepository) {
		super();
		this.produtoRepository = produtoRepository;
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public AtendimentoResponse adicionar(UUID atendimentoId, AdicionarProdutoRequest request) {

		Atendimento atendimento = atendimentoRepository.findById(new AtendimentoId(atendimentoId))
				.orElseThrow(() -> new ApplicationException("Atendimento não encontrado"));

		Produto produto = produtoRepository.findById(new ProdutoId(request.produtoId()))
				.orElseThrow(() -> new ApplicationException("Produto não encontrado"));

		atendimento.adicionarProduto(produto.getId(), request.quantidade(), produto.getValor());
		
		produto.baixarEstoque(request.quantidade());

		produtoRepository.salvar(produto);

		Atendimento salvo = atendimentoRepository.salvar(atendimento);

		Cliente cliente = clienteRepository.findById(salvo.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente não encontrado"));

		return AtendimentoResponse.from(salvo, cliente);
	}

}
