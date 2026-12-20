package com.barbearia.application.usecase.atendimento;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.atendimento.ItemAtendimentoId;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.ProdutoRepository;

@Service
public class RemoverProdutoAtendimento {
	
	private final AtendimentoRepository atendimentoRepository;
	private final ProdutoRepository produtoRepository;
	private final ClienteRepository clienteRepository;

	public RemoverProdutoAtendimento(AtendimentoRepository atendimentoRepository, ProdutoRepository produtoRepository,
			ClienteRepository clienteRepository) {
		this.atendimentoRepository = atendimentoRepository;
		this.produtoRepository = produtoRepository;
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public AtendimentoResponse removerProduto(UUID atendimentoId,UUID itemId) {

		Atendimento atendimento = atendimentoRepository.findById(new AtendimentoId(atendimentoId))
				.orElseThrow(() -> new ApplicationException("Atendimento Não Encontrado"));

		ItemAtendimento remove = atendimento.removerItem(new ItemAtendimentoId(itemId));
		
		Produto produto = produtoRepository.findById(remove.getProdutoId())
				.orElseThrow(() -> new ApplicationException("Produto Não Encontrado"));
		
		produto.voltarParaEstoque(remove.getQuantidade());	
		
		produtoRepository.salvar(produto);

		Atendimento salvo = atendimentoRepository.salvar(atendimento);

		Cliente cliente = clienteRepository.findById(salvo.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado"));

		return AtendimentoResponse.from(salvo, cliente);
	}
}
