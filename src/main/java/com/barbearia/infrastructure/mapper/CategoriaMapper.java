package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.infrastructure.entity.CategoriaEntity;

@Component
public class CategoriaMapper {
	
	public CategoriaEntity toEntity (Categoria obj) {
		
		return new CategoriaEntity(
				obj.getId().valor(),
				obj.getNome());
	}
	
	public Categoria toDomain(CategoriaEntity entity) {
		
		return new Categoria(new CategoriaId(
							entity.getId())
							,entity.getNome());
	}
	

}
