package com.barbearia.application.usecase.produto;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlterarProduto {

	private final ProdutoRepository produtoRepository;
	private final CategoriaRepository categoriaRepository;
	
	public AlterarProduto(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
		super();
		this.produtoRepository = produtoRepository;
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public ProdutoResponse alterar(UUID id, ProdutoRequest obj) {
		
		Produto produto = produtoRepository.findById(new ProdutoId(id))
				.orElseThrow(() -> new ApplicationException("Produto não encontrado"));
		
		Categoria categoria = categoriaRepository.findById(produto.getCategoriaId())
				.orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
		
		//Validar Alteração nome vazia e null , quantidade <0 , valor <=0
		produto.alterarNome(obj.nome(),obj.quantidade(),obj.valor());
	
		produtoRepository.salvar(produto);
		
		return ProdutoResponse.from(produto, categoria);
	}
	
}
