package com.barbearia.application.usecase.produto;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.ProdutoRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ExcluirProduto {

	private final ProdutoRepository produtoRepository;

	public ExcluirProduto(ProdutoRepository produtoRepository) {
		super();
		this.produtoRepository = produtoRepository;
	}

	@Transactional
	public void excluir(UUID id) {
		
		produtoRepository.findById(new ProdutoId(id))
				.orElseThrow(() -> new ApplicationException("Produto Não Encontrado"));
		

		produtoRepository.excluir(new ProdutoId(id));
	}
}
