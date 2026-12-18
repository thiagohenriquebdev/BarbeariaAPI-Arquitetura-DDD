package com.barbearia.infrastructure.web.exception;

	
import java.time.Instant;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.infrastructure.exception.InfrastructureException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	
	private ResponseEntity<ErroResponse> retornaErro(HttpStatus status, String mensagem, HttpServletRequest request) {

		ErroResponse erro = new ErroResponse(Instant.now(), status.value(), status.getReasonPhrase(), mensagem,
				request.getRequestURI());

		return ResponseEntity.status(status).body(erro);
	}

	//400 
	@ExceptionHandler(DomainException.class)
	public ResponseEntity<ErroResponse> domainException(DomainException e, HttpServletRequest request) {
		return retornaErro(HttpStatus.BAD_REQUEST, e.getMessage(), request);
	}
	
	// 404
	@ExceptionHandler(ApplicationException.class)
	public ResponseEntity<ErroResponse> applicationException(ApplicationException e , HttpServletRequest request) {
		return retornaErro(HttpStatus.NOT_FOUND,e.getMessage(), request);
	}
	//404
	@ExceptionHandler(InfrastructureException.class)
	public ResponseEntity<ErroResponse> infrastructureException(InfrastructureException e , HttpServletRequest request) {
		return retornaErro(HttpStatus.NOT_FOUND,e.getMessage(), request);
	}
	
	//409 
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ErroResponse> dataIntegrityViolationException (DataIntegrityViolationException e ,
			HttpServletRequest request) {
		
		e.printStackTrace();
		
		return retornaErro(HttpStatus.CONFLICT, "Não e possivel concluir a operação .", request);
	}
	
	//500 
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErroResponse> exceptionServer(Exception e , HttpServletRequest request) {
		
		e.printStackTrace();
		
		return retornaErro(HttpStatus.INTERNAL_SERVER_ERROR,"Erro Interno do servidor", request);
	}
	
	//400
	@Override
	protected ResponseEntity<Object> 
	handleMethodArgumentNotValid(MethodArgumentNotValidException e, HttpHeaders headers ,
			HttpStatusCode status , WebRequest request) {
		
		
		//formato do mensagem
		String mensagem =e.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + ": " + error.getDefaultMessage())
				.collect(Collectors.joining("; "));
		
		//mostrar o caminho
		String caminho = ((ServletWebRequest) request).getRequest().getRequestURI();
		
		//corpo do erro
		ErroResponse erro = new ErroResponse(Instant.now(),
				HttpStatus.BAD_REQUEST.value(),
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				mensagem,
				caminho);
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
	}

}
