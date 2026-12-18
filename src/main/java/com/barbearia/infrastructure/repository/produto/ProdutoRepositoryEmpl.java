package com.barbearia.infrastructure.repository.produto;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.ProdutoRepository;
import com.barbearia.infrastructure.entity.CategoriaEntity;
import com.barbearia.infrastructure.entity.ProdutoEntity;
import com.barbearia.infrastructure.mapper.ProdutoMapper;
import com.barbearia.infrastructure.repository.categoria.CategoriaJpaRepository;

@Repository
public class ProdutoRepositoryEmpl implements ProdutoRepository {

	private final ProdutoJpaRepository jpaRepository;
	private final ProdutoMapper mapper;
	private final CategoriaJpaRepository categoriaRepository;
	
	
	public ProdutoRepositoryEmpl(ProdutoJpaRepository jpaRepository, ProdutoMapper mapper,
			CategoriaJpaRepository categoriaRepository) {
		
		this.jpaRepository = jpaRepository;
		this.mapper = mapper;
		this.categoriaRepository = categoriaRepository;
	}
	
	@Override
	public Optional<Produto> findById(ProdutoId id) {
		return jpaRepository.findById(id.valor()).map(mapper::toDomain);
	}
	
	@Override
	public List<Produto> findAll() {
		return jpaRepository.findAll()
				.stream()
				.map(mapper::toDomain)
				.toList();
	}
	
	@Override
	public Produto salvar (Produto obj) {
		
		UUID categoriaId = obj.getCategoriaId().valor();
		
		CategoriaEntity categoria = categoriaRepository.findById(categoriaId).orElseThrow();
		
		ProdutoEntity entity = mapper.toEntity(obj, categoria);
		
		ProdutoEntity salvo = jpaRepository.save(entity);
		
		return mapper.toDomain(salvo);
	}
	
	@Override
	public void excluir(ProdutoId id) {
		jpaRepository.deleteById(id.valor());
	}
	
	
	
	
}
