package br.edu.utfpr.td.tsi.ecommerce.orquestrador.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.CepClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.EmailClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.EntregaClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.FiscalClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.PagamentoClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Cep;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Compra;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Produto;

import org.springframework.stereotype.Service;

@Service
public class CompraService {

	@Autowired
    private CepClient cepClient;

    @Autowired
    private EmailClient emailClient;

    @Autowired
    private PagamentoClient pagamentoClient;

    @Autowired
    private FiscalClient fiscalClient;

    @Autowired
    private EntregaClient entregaClient;
    
    @Autowired
    private ProdutoService produtoService;
    
    public Compra processarCompra(Compra compra) {

        System.out.println("1. Loja Web exibe catálogo de produtos");

        System.out.println("2. Usuário escolhe produtos para comprar");

        System.out.println("3. Usuário informa dados de pagamento e endereço de entrega");
        
        System.out.println(compra.toString());

        System.out.println("4. Usuário informa CEP para preenchimento automático do endereço");
        Cep cep = buscarCEP(compra.getEndereco().getCep());

        compra.getEndereco().setCidade(cep.getCidade());
        compra.getEndereco().setEstado(cep.getEstado());
        compra.getEndereco().setLogradouro(cep.getLogradouro());
        
        System.out.println(compra.toString());

        System.out.println("5. Usuário confirma a compra");
        
        System.out.println("6. Sistema envia e-mail de confirmação da compra");
        enviarEmailCompra(compra);
        
        System.out.println("7. Sistema realiza a transação de pagamento");

        compra = processarPagamento(compra);
        
        System.out.println(compra.toString());

        System.out.println("8. Sistema envia e-mail com resultado do pagamento");
        enviarEmailPagamento(compra);
        
        System.out.println("9. Sistema gera nota fiscal e baixa o estoque");
        compra = emitirNota(compra);
        
        List<Produto> produtosAtualizados = produtoService.atualizar(compra.getProdutos());

        System.out.println(produtosAtualizados.toString());
        
        System.out.println("Estoque atualizado");
        
        System.out.println(compra.toString());

        System.out.println("10.Sistema envia e-mail com a nota fisca");
        enviarEmailNota(compra);

        System.out.println("11.Sistema disponibiliza produtos para entrega");

        compra = gerarEntrega(compra);

        System.out.println(compra.toString());

        System.out.println("12.Sistema envia e-mail com dados da entrega");
        enviarEmailEntrega(compra);

        System.out.println("COMPRA FINALIZADA");

        return compra;
    }

    //cep
    public Cep buscarCEP(String cep) {
        return cepClient.buscarCEP(cep);
    }
    
    //pagamento
    public Compra processarPagamento(Compra compra) {
        return pagamentoClient.processarPagamento(compra);
    }
    
    //nota
    public Compra emitirNota(Compra compra) {
        return fiscalClient.emitirNota(compra);
    }
    
    //entrega
    public Compra gerarEntrega(Compra compra) {
        return entregaClient.gerarEntrega(compra);
    }

    //email
    public boolean enviarEmailCompra(Compra compra) {
        return emailClient.enviarEmailCompra(compra);
    }
    
    public boolean enviarEmailPagamento(Compra compra) {
        return emailClient.enviarEmailPagamento(compra);
    }
    
    public boolean enviarEmailNota(Compra compra) {
        return emailClient.enviarEmailNota(compra);
    }
    
    public boolean enviarEmailEntrega(Compra compra) {
        return emailClient.enviarEmailEntrega(compra);
    }

}
