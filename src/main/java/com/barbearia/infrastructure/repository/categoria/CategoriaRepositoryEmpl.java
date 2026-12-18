package com.barbearia.infrastructure.repository.categoria;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.infrastructure.entity.CategoriaEntity;
import com.barbearia.infrastructure.mapper.CategoriaMapper;

@Repository
public class CategoriaRepositoryEmpl implements CategoriaRepository{
	
	private final CategoriaJpaRepository repository;
	private final CategoriaMapper mapper;
	
	public CategoriaRepositoryEmpl(CategoriaJpaRepository repository, CategoriaMapper mapper) {
		
		this.repository = repository;
		this.mapper = mapper;
	}
	
	@Override
	public Optional<Categoria> findById(CategoriaId id) {
		return repository.findById(id.valor()).map(mapper::toDomain);
	}
	
	@Override
	public List<Categoria> findAll() {
		return repository.findAll().stream().map(mapper::toDomain).toList();
	}
	
	@Override
	public Categoria salvar(Categoria obj) {
		
		CategoriaEntity categoria =mapper.toEntity(obj);
		
		CategoriaEntity salvar = repository.save(categoria);
		
		return mapper.toDomain(salvar);
		
	}
	
	@Override
	public void excluir(CategoriaId id) {
		
		 repository.deleteById(id.valor());
		
	}
	
	

}
