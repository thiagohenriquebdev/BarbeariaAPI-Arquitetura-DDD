package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.AdicionarProdutoRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.atendimento.AdicionarProdutoAoAtendimento;
import com.barbearia.application.usecase.atendimento.AtendimentosCancelados;
import com.barbearia.application.usecase.atendimento.BuscarAtendimentoAtual;
import com.barbearia.application.usecase.atendimento.CancelarAtendimento;
import com.barbearia.application.usecase.atendimento.ChamarProximoCliente;
import com.barbearia.application.usecase.atendimento.ExcluirAtendimento;
import com.barbearia.application.usecase.atendimento.ListarAtendimentos;
import com.barbearia.application.usecase.atendimento.RemoverProdutoAtendimento;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/atendimento")
public class AtendimentoResource {
	
	private final AtendimentosCancelados atendimentosCancelados;
	private final ChamarProximoCliente chamarProximoCliente;
	private final CancelarAtendimento cancelarAtendimento;
	private final ListarAtendimentos listarAtendimentos;
	private final AdicionarProdutoAoAtendimento adicionarProdutoAoAtendimento;
	private final BuscarAtendimentoAtual buscarAtendimentoAtual;
	private final ExcluirAtendimento excluirAtendimento;
	private final RemoverProdutoAtendimento removerProdutoAtendimento;
	
	public AtendimentoResource(
			AtendimentosCancelados atendimentosCancelados,
			ChamarProximoCliente chamarProximoCliente,
			CancelarAtendimento cancelarAtendimento,
			ListarAtendimentos listarAtendimentos,
			AdicionarProdutoAoAtendimento adicionarProdutoAoAtendimento,
			BuscarAtendimentoAtual buscarAtendimentoAtual,
			ExcluirAtendimento excluirAtendimento,
			RemoverProdutoAtendimento removerProdutoAtendimento) {

		this.atendimentosCancelados = atendimentosCancelados;
		this.chamarProximoCliente = chamarProximoCliente;
		this.cancelarAtendimento = cancelarAtendimento;
		this.listarAtendimentos = listarAtendimentos;
		this.adicionarProdutoAoAtendimento = adicionarProdutoAoAtendimento;
		this.buscarAtendimentoAtual = buscarAtendimentoAtual;
		this.excluirAtendimento = excluirAtendimento;
		this.removerProdutoAtendimento = removerProdutoAtendimento;
	}

	//findAll = Buscar Todos Atendimento ativos
	@GetMapping
	public ResponseEntity<List<AtendimentoResponse>> listar() {
		 return ResponseEntity.status(HttpStatus.OK).body(listarAtendimentos.listar());
	}
	
	//Buscar Atendimento Atual (Metodo De Enum == ATENDIMENTO_EM_ANDAMENTO)
	@GetMapping ("/atual")
	public ResponseEntity<AtendimentoResponse> buscar() {
		return ResponseEntity.status(HttpStatus.OK).body(buscarAtendimentoAtual.buscar());
	}
	
	//Mostrar = Mostrar Todos Clientes Que Foram Embora == enum.CANCELADO
	@GetMapping("/cancelados")
	public ResponseEntity <List<AtendimentoResponse>> buscarCancelados() {
		return ResponseEntity.status(HttpStatus.OK).body(atendimentosCancelados.buscarCancelados());
	}
	
	//Chamar Proximo = Chama o proximo na fila (Metodo de Enum ==AGUARDANDO_NA_FILA + Validação de Quem Chegou 1)
	@PutMapping ("/chamar-proximo")
	public ResponseEntity<AtendimentoResponse> chamar() {
		return ResponseEntity.status(HttpStatus.OK).body(chamarProximoCliente.chamar());
	}
	
	//Adicionar Produto = Adiciona o Produto Ao Atendimento(Faz Validação se o Atendimento e valido)
	@PutMapping("/{id}/adiciona-produto")
	public ResponseEntity<AtendimentoResponse> adicionar(@PathVariable UUID id,@Valid @RequestBody AdicionarProdutoRequest request) {
		return ResponseEntity.status(HttpStatus.OK).body(adicionarProdutoAoAtendimento.adicionar(id, request));
	}
	
	//Remove Produto ligado ao Atendimento  = Remove o Produto ligado ao Atendimento(Faz Validação se o Atendimento e valido)
	@DeleteMapping("/{id}/item/{itemId}")
	public ResponseEntity<AtendimentoResponse> removerProduto(@PathVariable UUID id ,@PathVariable UUID itemId) {
		return ResponseEntity.status(HttpStatus.OK).body(removerProdutoAtendimento.removerProduto(id, itemId));
	}
	
	//Cancelar = Cancelar Atendimento e deixa salvo o registro do cliente ir embora(Para Verificar Cliente Que Vao Embora)
	@PutMapping ("/{id}/cancelar")
	public ResponseEntity<Void> cancelar(@PathVariable UUID id) {
		cancelarAtendimento.cancelar(id);
		
		return ResponseEntity.ok().build();
	}
	
	//Excluir = Excluir Cliente (Clientes Que Nao Sao Util salvar ou Registrados errados)
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable UUID id) {
		excluirAtendimento.excluir(id);
	
		return ResponseEntity.noContent().build();
	}




}
