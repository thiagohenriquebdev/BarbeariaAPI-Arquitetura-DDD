package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.dto.response.ClienteResponse;
import com.barbearia.application.usecase.cliente.AlterarCliente;
import com.barbearia.application.usecase.cliente.BuscarCliente;
import com.barbearia.application.usecase.cliente.CadastrarCliente;
import com.barbearia.application.usecase.cliente.ListarClientes;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/cliente")
public class ClienteResource {


	private final CadastrarCliente cadastrarCliente;
	private final ListarClientes listarClientes;
	private final BuscarCliente buscarCliente;
	private final AlterarCliente alterarCliente;

	public ClienteResource(CadastrarCliente cadastrarCliente, ListarClientes listarClientes,
			BuscarCliente buscarCliente, AlterarCliente alterarCliente) {
		
		this.cadastrarCliente = cadastrarCliente;
		this.listarClientes = listarClientes;
		this.buscarCliente = buscarCliente;
		this.alterarCliente = alterarCliente;
	}

	//findAll = Buscar Todos Clientes
	@GetMapping
	public ResponseEntity<List<ClienteResponse>> listar() {
		return ResponseEntity.status(HttpStatus.OK).body(listarClientes.listar());
	}
	
	//findById = buscar cliente pelo id
	@GetMapping ("/{id}")
	public ResponseEntity<ClienteResponse> buscar(@PathVariable UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(buscarCliente.buscar(id));
	}
	
	//salvar = salvar cliente
	@PostMapping
	public ResponseEntity<AtendimentoResponse> salvar(@Valid @RequestBody ClienteRequest obj) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarCliente.salvar(obj));
	}
	
	//alterar = alterar o nome do cliente
	@PutMapping("/{id}")
	public ResponseEntity<ClienteResponse> alterar(@PathVariable UUID id ,@Valid @RequestBody ClienteRequest clienteRequest) {
		return ResponseEntity.status(HttpStatus.OK).body(alterarCliente.alterar(id,clienteRequest));	
	}
}
