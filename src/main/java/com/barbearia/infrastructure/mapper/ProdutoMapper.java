package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.infrastructure.entity.CategoriaEntity;
import com.barbearia.infrastructure.entity.ProdutoEntity;

@Component
public class ProdutoMapper {
	
	
	public ProdutoEntity toEntity(Produto obj , CategoriaEntity categoria) {
		
		return new ProdutoEntity (
				obj.getId().valor(),
				obj.getNome(),
				obj.getValor(),
				obj.getQuantidade(),
				categoria);
		

	}
	
	public  Produto toDomain(ProdutoEntity entity) {

		return new Produto(new ProdutoId(entity.getId())
				,entity.getNome()
				,entity.getValor()
				,entity.getQuantidade()		
				,new CategoriaId(entity.getCategoria().getId()));		
				
	}

}
