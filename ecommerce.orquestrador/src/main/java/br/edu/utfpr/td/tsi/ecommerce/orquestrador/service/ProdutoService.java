package br.edu.utfpr.td.tsi.ecommerce.orquestrador.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.client.ProdutoClient;
import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Produto;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoClient produtoClient;

    public List<Produto> listarProdutos() {
        return produtoClient.buscarProdutos();
    }
    
    public List<Produto> atualizar(List<Produto> produtos) {
        return produtoClient.atualizar(produtos);
    }
}
