package br.edu.utfpr.td.tsi.ecommerce.entrega.Model;

import java.util.List;

public class Compra {
	private Long id;
	private Cliente cliente; 
	private Endereco endereco;
	private List <Produto> produtos;
	private Pagamento pagamento;
	private NFe nfe;
	private Entregador entregador;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public Endereco getEndereco() {
		return endereco;
	}
	public void setEndereco(Endereco endereco) {
		this.endereco = endereco;
	}
	public List<Produto> getProdutos() {
		return produtos;
	}
	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}
	public Pagamento getPagamento() {
		return pagamento;
	}
	public void setPagamento(Pagamento pagamento) {
		this.pagamento = pagamento;
	}
	public NFe getNfe() {
		return nfe;
	}
	public void setNfe(NFe nfe) {
		this.nfe = nfe;
	}
	public Entregador getEntregador() {
		return entregador;
	}
	public void setEntregador(Entregador entregador) {
		this.entregador = entregador;
	}
}
