package br.edu.utfpr.td.tsi.ecommerce.orquestrador.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Cep;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Cliente;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Compra;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Endereco;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Pagamento;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Produto;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.service.CompraService;

@Controller
public class CompraController {

    @Autowired
    private CompraService compraService;

    @GetMapping("/buscar-cep")
    public String buscarCep(@RequestParam String cep, Model model) {

        Cep resultado = compraService.buscarCEP(cep);

        model.addAttribute("cep", resultado);

        return "cep";
    }
    
    @PostMapping("/comprar")
    public String comprar() {

        System.out.println("Botão comprar clicado - iniciando orquestração");

        Compra compra = new Compra();
        
        //dados
        
        compra.setId(1L);

        // Cliente
        Cliente cliente = new Cliente();
        cliente.setId("c001");
        cliente.setNome("Lucas Bernardi");
        cliente.setEmail("lucas@email.com");
        compra.setCliente(cliente);

        // Pagamento
        Pagamento pagamento = new Pagamento();
        pagamento.setId(10L);
        pagamento.setMeioPagamento("CARTAO_CREDITO");
        pagamento.setStatus("Não Processado");
        pagamento.setParcelas("3");
        pagamento.setValor(3620L);
        compra.setPagamento(pagamento);

        // Endereço
        Endereco endereco = new Endereco();
        endereco.setCep("85900-000");
        endereco.setLogradouro("Rua Exemplo");
        endereco.setBairro("Centro");
        endereco.setCidade("Toledo");
        endereco.setEstado("PR");
        endereco.setNumero(123);
        compra.setEndereco(endereco);

        // Produtos
        List<Produto> produtos = new ArrayList<>();

        Produto p1 = new Produto();
        p1.setId("p001");
        p1.setNome("Notebook Dell");
        p1.setUrlImagem("https://cdn.awsli.com.br/600x450/2179/2179851/produto/346101469/notebook-dell-vostro-3401--8--6bdzezwqu6.png");
        p1.setPreco(new BigDecimal("3500.00"));
        p1.setQuantidadeEmEstoque(1);

        Produto p2 = new Produto();
        p2.setId("p002");
        p2.setNome("Mouse Gamer");
        p2.setUrlImagem("https://m.media-amazon.com/images/I/61LtuGzXeaL._AC_SL1500_.jpg");
        p2.setPreco(new BigDecimal("120.00"));
        p2.setQuantidadeEmEstoque(2);

        produtos.add(p1);
        produtos.add(p2);

        compra.setProdutos(produtos);

        compraService.processarCompra(compra);

        return "redirect:/listar-produtos";
    }
}
