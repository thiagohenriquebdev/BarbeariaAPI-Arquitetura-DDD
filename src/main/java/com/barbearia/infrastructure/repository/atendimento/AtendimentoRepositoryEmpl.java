package com.barbearia.infrastructure.repository.atendimento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.atendimento.ItemAtendimento;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;
import com.barbearia.infrastructure.entity.ItemAtendimentoEntity;
import com.barbearia.infrastructure.entity.ProdutoEntity;
import com.barbearia.infrastructure.exception.InfrastructureException;
import com.barbearia.infrastructure.mapper.AtendimentoMapper;
import com.barbearia.infrastructure.mapper.ItemAtendimentoMapper;
import com.barbearia.infrastructure.repository.cliente.ClienteJpaRepository;
import com.barbearia.infrastructure.repository.produto.ProdutoJpaRepository;

@Repository
public class AtendimentoRepositoryEmpl implements AtendimentoRepository {
	
	
	private final AtendimentoMapper atendimentoMapper;
	private final AtendimentoJpaRepository atendimentoJpaRepository;
	private final ClienteJpaRepository clienteJpaRepository;
	private final ProdutoJpaRepository produtoJpaRepository;
	private final ItemAtendimentoMapper itemAtendimentoMapperr;

	public AtendimentoRepositoryEmpl(AtendimentoMapper atendimentoMapper,
			AtendimentoJpaRepository atendimentoJpaRepository, ClienteJpaRepository clienteJpaRepository,
			ProdutoJpaRepository produtoJpaRepository, ItemAtendimentoMapper itemAtendimentoMapperr) {
		super();
		this.atendimentoMapper = atendimentoMapper;
		this.atendimentoJpaRepository = atendimentoJpaRepository;
		this.clienteJpaRepository = clienteJpaRepository;
		this.produtoJpaRepository = produtoJpaRepository;
		this.itemAtendimentoMapperr = itemAtendimentoMapperr;
	}

	//listar todos atendimentos
	@Override
	public List<Atendimento> findAll() {
		return atendimentoJpaRepository.findAll().stream()
				.map(atendimentoMapper::toDomain).toList();
	}

	//mostrar o atendimento atual
    @Override
    public Optional<Atendimento> findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento status) {
        return atendimentoJpaRepository
                .findFirstByStatusAtendimentoOrderByDataChegadaAsc(status)   
                .map(atendimentoMapper::toDomain);                          
                                                               
    }
	
    //salvar o atendimento e atualizar os produtos relacionado ao atendimento 
	@Override
	public Atendimento salvar(Atendimento atendimento) {
		
		UUID clienteId = atendimento.getClienteId().id(); 
		
		ClienteEntity cliente = clienteJpaRepository.findById(clienteId).orElseThrow(()
				-> new InfrastructureException("Cliente Não encontrado"));
		
		AtendimentoEntity atendimentoEntity = atendimentoMapper.toEntity(atendimento, cliente);
		

		
		for (ItemAtendimento item : atendimento.getItems()) {
			
			ProdutoEntity produto = produtoJpaRepository.findById(item.getProdutoId().valor())
					.orElseThrow(() -> new InfrastructureException("Nenhum Produto Encontrado"));
			
			ItemAtendimentoEntity itemEntity = itemAtendimentoMapperr.toEntity(item, atendimentoEntity, produto);
			
			atendimentoEntity.getItem().add(itemEntity);
			
		}
			
		
		AtendimentoEntity salvo = atendimentoJpaRepository.save(atendimentoEntity);
		
		return atendimentoMapper.toDomain(salvo);
	}
	
	//mostrar o atendimento pelo id
	@Override
	public Optional<Atendimento> findById(AtendimentoId id) {
		return atendimentoJpaRepository.findById(id.id()).map(atendimentoMapper::toDomain);	 
	}
	
	//remover o atendimento
	@Override
	public void remove(AtendimentoId atendimentoId) {

		atendimentoJpaRepository.deleteById(atendimentoId.id());
	}
	
	

}
