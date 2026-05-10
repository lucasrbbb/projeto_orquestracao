package br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto;

public class Pagamento {
	private Long id;
    private String meioPagamento;
    private String status;
    private String parcelas;
    private Long valor;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getMeioPagamento() {
		return meioPagamento;
	}
	public void setMeioPagamento(String meioPagamento) {
		this.meioPagamento = meioPagamento;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getParcelas() {
		return parcelas;
	}
	public void setParcelas(String parcelas) {
		this.parcelas = parcelas;
	}
	public Long getValor() {
		return valor;
	}
	public void setValor(Long valor) {
		this.valor = valor;
	}
}
