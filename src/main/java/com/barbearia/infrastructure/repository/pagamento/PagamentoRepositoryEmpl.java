package com.barbearia.infrastructure.repository.pagamento;

import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.repository.PagamentoRepository;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.PagamentoEntity;
import com.barbearia.infrastructure.exception.InfrastructureException;
import com.barbearia.infrastructure.mapper.PagamentoMapper;
import com.barbearia.infrastructure.repository.atendimento.AtendimentoJpaRepository;

@Repository
public class PagamentoRepositoryEmpl implements PagamentoRepository {
	
	private PagamentoJpaRepository pagamentoJpaRepository;
	private PagamentoMapper mapper;
	private AtendimentoJpaRepository atendimentoJpaRepository;
	
	public PagamentoRepositoryEmpl(PagamentoJpaRepository pagamentoJpaRepository, PagamentoMapper mapper,
			AtendimentoJpaRepository atendimentoJpaRepository) {
		
		this.pagamentoJpaRepository = pagamentoJpaRepository;
		this.mapper = mapper;
		this.atendimentoJpaRepository = atendimentoJpaRepository;
	}

	@Override
	public Pagamento salvar(Pagamento obj) {
		
		UUID atendimentoId = obj.getAtendimentoId().id();
		
		AtendimentoEntity entity = atendimentoJpaRepository.findById(atendimentoId)
				.orElseThrow(() -> new InfrastructureException("Atendimento Não Encontrado"));
		
		PagamentoEntity pagamentoEntity=mapper.toEntity(obj, entity);
		
		PagamentoEntity salvo = pagamentoJpaRepository.save(pagamentoEntity);
		
		return mapper.toDomain(salvo);
	}
	
}
