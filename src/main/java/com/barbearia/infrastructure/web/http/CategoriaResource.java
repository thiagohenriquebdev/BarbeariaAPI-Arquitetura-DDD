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

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.usecase.categoria.AlterarCategoria;
import com.barbearia.application.usecase.categoria.BuscarCategoria;
import com.barbearia.application.usecase.categoria.CadastrarCategoria;
import com.barbearia.application.usecase.categoria.ExcluirCategoria;
import com.barbearia.application.usecase.categoria.ListarCategorias;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/categoria")
public class CategoriaResource {
	
	private final ListarCategorias listarCategorias;
	private final CadastrarCategoria cadastrarCategoria;
	private final BuscarCategoria buscarCategoria;
	private final ExcluirCategoria excluirCategoria;
	private final AlterarCategoria alterarCategoria;

	public CategoriaResource(ListarCategorias listarCategorias, CadastrarCategoria cadastrarCategoria,
			BuscarCategoria buscarCategoria, ExcluirCategoria excluirCategoria, AlterarCategoria alterarCategoria) {
		
		this.listarCategorias = listarCategorias;
		this.cadastrarCategoria = cadastrarCategoria;
		this.buscarCategoria = buscarCategoria;
		this.excluirCategoria = excluirCategoria;
		this.alterarCategoria = alterarCategoria;
	}

	//findAll = Mostrar todas Categorias 
	@GetMapping
	public ResponseEntity<List<CategoriaResponse>> listar() {
		return ResponseEntity.status(HttpStatus.OK).body(listarCategorias.listar());
	}
	
	//findById = Mostrar Categoria por id
	@GetMapping("/{id}")
	public ResponseEntity<CategoriaResponse> buscar(@PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarCategoria.buscar(id));
	}
	
	// salvar = salvar Categoria
	@PostMapping
	public ResponseEntity<CategoriaResponse> salvar(@Valid @RequestBody CategoriaRequest obj) {
	
		return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarCategoria.salvar(obj));
	}
	
	// alterar = alterar Categoria 
	@PutMapping ("/{id}")
	public ResponseEntity<CategoriaResponse> alterar(@PathVariable UUID id,@Valid @RequestBody CategoriaRequest obj) {
		
		
		return ResponseEntity.status(HttpStatus.OK).body(alterarCategoria.alterar(id,obj));
	}
	
	//deletar = deletar categoria
	@DeleteMapping ("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable UUID id) {
		
		excluirCategoria.excluir(id);	
		
		return ResponseEntity.noContent().build();
		
		
	}
	
	
}
