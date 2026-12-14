package com.barbearia.domain.enums;

public enum FormaPagamento {
	
	PENDENTE("Pendente"),
	DINHEIRO("Dinheiro"),
	CARTAO("Cartao"),
	PIX("Pix");
	
	private final String message;

	private FormaPagamento(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
	
	
	

}
