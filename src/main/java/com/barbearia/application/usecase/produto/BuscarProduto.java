package com.barbearia.application.usecase.produto;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;

@Service
public class BuscarProduto {

	private final ProdutoRepository produtoRepository;
	private final CategoriaRepository categoriaRepository;

	public BuscarProduto(ProdutoRepository produtoRepository,CategoriaRepository categoriaRepository) {
		this.produtoRepository = produtoRepository;
		this.categoriaRepository=categoriaRepository;
	}
	
	
	public ProdutoResponse buscar(UUID id) {
		
		Produto produto = produtoRepository
				.findById(new ProdutoId(id)).orElseThrow(() -> new ApplicationException("Produto Não Encontrado"));
		
		Categoria categoria = categoriaRepository
				.findById(produto.getCategoriaId()).orElseThrow(() ->  new ApplicationException("Categoria Não Encontrada"));
		
		return ProdutoResponse.from(produto, categoria);
	}
}
