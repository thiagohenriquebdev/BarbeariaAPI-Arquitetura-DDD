package com.barbearia.domain.model.atendimento;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.produto.ProdutoId;

public class Atendimento {

	private AtendimentoId id;
	private Instant dataChegada;
	private Instant dataAtendimento;
	private Instant terminioAtendimento;
	private BigDecimal valorAtualizado;
	
	private StatusAtendimento statusAtendimento;
	private ClienteId clienteId;
	private List<ItemAtendimento> items = new ArrayList<>();

	
	public Atendimento(AtendimentoId id,ClienteId clienteId, Instant dataChegada, Instant dataAtendimento, Instant terminioAtendimento,
			BigDecimal valorAtualizado,StatusAtendimento statusAtendimento,List<ItemAtendimento> items) {
		this.id = id;
		if (clienteId ==null) throw new DomainException("Para Iniciar Um Atendimento , Deve Existir um cliente .");
		
		this.clienteId=clienteId;
		this.dataChegada = dataChegada;
		this.dataAtendimento = dataAtendimento;
		this.terminioAtendimento = terminioAtendimento;
		this.valorAtualizado=valorAtualizado;
		this.statusAtendimento = statusAtendimento;
		this.items= new ArrayList<>(items);
	}
	
	public Atendimento(ClienteId clienteId) {
		this(new AtendimentoId(),
				clienteId,
				Instant.now(),
				null,
				null,
				BigDecimal.ZERO,StatusAtendimento.AGUARDANDO_FILA,
				new ArrayList<>());
	}
	public AtendimentoId getId() {
		return id;
	}

	public Instant getDataChegada() {
		return dataChegada;
	}

	public Instant getDataAtendimento() {
		return dataAtendimento;
	}

	public Instant getTerminioAtendimento() {
		return terminioAtendimento;
	}

	public BigDecimal getValorAtualizado() {
		return valorAtualizado;
	}

	public StatusAtendimento getStatusAtendimento() {
		return statusAtendimento;
	}

	public ClienteId getClienteId() {
		return clienteId;
	}

	public List<ItemAtendimento> getItems() {
		return List.copyOf(items);
	}

	//Iniciar Atendimento
	public void iniciarAtendimento() {
		if (statusAtendimento != StatusAtendimento.AGUARDANDO_FILA)	throw new DomainException("So e Possivel Chamar Cliente que esta na Fila!");
		if (clienteId ==null) throw new DomainException("Para Iniciar Um Atendimento , Deve Existir um cliente .");
		this.statusAtendimento=StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO;
		this.dataAtendimento=Instant.now();
	}
	
	//Adicionar Produto Ao Atendimento
	public void adicionarProduto(ProdutoId produtoId,int quantidade ,BigDecimal valorUnitario) {
		if (quantidade <= 0) throw new DomainException("Quantidade Tem Que Ser Maior Que 0");
		if (valorUnitario.compareTo(BigDecimal.ZERO) <= 0) throw new DomainException("Valor Deve Ser Maior Que 0");
		if (statusAtendimento !=StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO &&
				statusAtendimento !=StatusAtendimento.AGUARDANDO_FILA) throw new DomainException("So e Possivel Adicionar Produto em Cliente em Andamento ou Na Fila");
		
		items.add(new ItemAtendimento(produtoId,quantidade,valorUnitario));	
	}
	
	//Remover Produto Do Atendimento
	public  ItemAtendimento removerItem(ItemAtendimentoId id) {
		
		if (statusAtendimento !=StatusAtendimento.AGUARDANDO_FILA &&
				statusAtendimento != StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO) {
			throw new DomainException("So e Possivel Remover Um Produto de um Atendimente em Andamento ou na fila !");
		}
		
		ItemAtendimento item =items.stream()
				.filter(i ->i.getId().equals(id))
				.findFirst()
				.orElseThrow(() -> new DomainException("Produto Não Encontrado"));
		
		items.remove(item);
		return item;
		
	}

	//finalizar o Atendimento
	public void finalizar() {
		if (statusAtendimento != StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO) throw new DomainException("So e Possivel Finalizar Atendimento em Andamento");
		
		this.statusAtendimento=StatusAtendimento.ATENDIMENTO_FINALIZADO;
		this.terminioAtendimento=Instant.now();
				
	}
	
	//Cancelar (Cliente Foi Embora)
	public void cancelar() {
		
		if(statusAtendimento != StatusAtendimento.AGUARDANDO_FILA) throw new  DomainException("So Pode Cancelar quem esta na fila");
		if(!items.isEmpty()) throw new DomainException("So Pode Cancelar Clientes Que Não Contem Produtos Consumidos!");
		
		this.statusAtendimento=StatusAtendimento.CANCELADO;
	}
	
	//Excluir Atendimento (Adicionou um cliente errado e Quer Apagar)
	public void excluirAtendimento() {
		if (!items.isEmpty()) throw new DomainException("E Possivel Excluir Atendimento Somente sem Produtos Adicionados.");
	}

	public BigDecimal getTotal() {
		return items.stream().map(ItemAtendimento::getSubTotal)
				.reduce(BigDecimal.ZERO,BigDecimal::add);
	}
	
	

}
