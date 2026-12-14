package com.barbearia.application.usecase.pagamento;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.FinalizarAtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;

import jakarta.transaction.Transactional;

@Service
public class FinalizarAtendimento {

	private final PagamentoRepository pagamentoRepository;
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public FinalizarAtendimento(PagamentoRepository pagamentoRepository, AtendimentoRepository atendimentoRepository,
			ClienteRepository clienteRepository) {
		super();
		this.pagamentoRepository = pagamentoRepository;
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public FinalizarAtendimentoResponse finalizar(PagamentoRequest request) {
		
		Atendimento atendimento=atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO)
				.orElseThrow(() -> new ApplicationException("Nenhum Cliente EM Atendimento"));
		
		Cliente cliente = clienteRepository.findById(new ClienteId(atendimento.getClienteId().id()))
				.orElseThrow(() -> new ApplicationException("Cliente Não Encontrado"));
		
		atendimento.finalizar();
		
		Pagamento pagamento = new Pagamento(new AtendimentoId(atendimento.getId().id())
				,atendimento.getTotal()
				,request.formaPagamento());
		
		pagamento.confirma(pagamento.getFormaPagamento());

		Pagamento pagamentoSalvo = pagamentoRepository.salvar(pagamento);
		Atendimento atendimentoSalvo = atendimentoRepository.salvar(atendimento);
		Cliente clienteSalvo = clienteRepository.salvar(cliente);
		
		
		return FinalizarAtendimentoResponse.from(atendimentoSalvo, pagamentoSalvo, clienteSalvo);
		
	}
	
	
}
