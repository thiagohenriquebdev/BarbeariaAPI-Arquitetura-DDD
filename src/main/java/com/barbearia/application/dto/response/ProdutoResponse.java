package com.barbearia.application.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;

public record ProdutoResponse (String nome,
							   BigDecimal valor,
							   int quantidade,
							   UUID produtoId,
							   UUID categoriaId){
	
	public static ProdutoResponse from(Produto obj,Categoria categoria) {
		
		return new ProdutoResponse(obj.getNome()
				,obj.getValor()
				,obj.getQuantidade()
				,obj.getId().valor(),
				categoria.getId().valor());
	}
}

	
