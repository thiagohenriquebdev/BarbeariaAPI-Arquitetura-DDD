package com.barbearia.application.usecase.produto;

import java.awt.im.InputContext;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;

@Service
public class CadastrarProduto {
	
	
	private final ProdutoRepository produtoRepository;
	private final CategoriaRepository categoriaRepository;

	public CadastrarProduto(ProdutoRepository produtoRepository,CategoriaRepository categoriaRepository) {
		super();
		this.produtoRepository = produtoRepository;
		this.categoriaRepository=categoriaRepository;
	}
	
	public ProdutoResponse salvar(ProdutoRequest obj) {
		
		Produto produto =new Produto(
				obj.nome(),
				obj.valor(),
				obj.quantidade(),
				new CategoriaId(obj.categoriaId()));			
		
		Categoria categoria = categoriaRepository
				.findById(produto.getCategoriaId()).orElseThrow(() -> new DomainException("Categoria Null"));
		
		produtoRepository.salvar(produto);
		
		return ProdutoResponse.from(produto, categoria);
	}

}
