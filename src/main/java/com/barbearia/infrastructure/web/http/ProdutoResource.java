package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.usecase.produto.AlterarProduto;
import com.barbearia.application.usecase.produto.BuscarProduto;
import com.barbearia.application.usecase.produto.CadastrarProduto;
import com.barbearia.application.usecase.produto.ExcluirProduto;
import com.barbearia.application.usecase.produto.ListarProdutos;

import jakarta.validation.Valid;


@RestController
@RequestMapping ("/produto")
public class ProdutoResource {

	private final ListarProdutos listarProdutos;
	private final BuscarProduto buscarProduto;
	private final CadastrarProduto cadastrarProduto;
	private final AlterarProduto alterarProduto;
	private final ExcluirProduto excluirProduto;

	public ProdutoResource(ListarProdutos listarProdutos, BuscarProduto buscarProduto,
			CadastrarProduto cadastrarProduto, AlterarProduto alterarProduto, ExcluirProduto excluirProduto) {
		
		this.listarProdutos = listarProdutos;
		this.buscarProduto = buscarProduto;
		this.cadastrarProduto = cadastrarProduto;
		this.alterarProduto = alterarProduto;
		this.excluirProduto = excluirProduto;
	}

	//findAll = mostrar todos produtos
	@GetMapping
	public ResponseEntity<List<ProdutoResponse>> listar() {
		
		return ResponseEntity.status(HttpStatus.OK).body(listarProdutos.listar());
	}
	
	//findById = buscar pelo id
	@GetMapping ("/{id}")
	public ResponseEntity<ProdutoResponse> buscar(@PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarProduto.buscar(id));
	}
	
	//salvar = salvar o produto
	@PostMapping
	public ResponseEntity<ProdutoResponse> salvar(@Valid @RequestBody ProdutoRequest obj) {	
		return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarProduto.salvar(obj));	
	}
	
	//alterar = alterar o produto 
	@PutMapping ("/{id}")
	public ResponseEntity<ProdutoResponse> alterar(@PathVariable UUID id ,@Valid @RequestBody ProdutoRequest obj) {	
		return ResponseEntity.status(HttpStatus.OK).body(alterarProduto.alterar(id, obj));
	}
	
	//deletar = deletar o produto
	@DeleteMapping ("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable UUID id) {
		

		
		excluirProduto.excluir(id);
		
		return ResponseEntity.noContent().build();
	}
	

	
}
