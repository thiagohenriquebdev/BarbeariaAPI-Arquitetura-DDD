package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.pagamento.PagamentoId;

public interface PagamentoRepository {

	Optional<Pagamento> findById(PagamentoId id);
	
	List<Pagamento> findAll();
	
	Pagamento salvar(Pagamento pagamento);
}
