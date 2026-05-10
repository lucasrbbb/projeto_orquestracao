package br.edu.utfpr.td.tsi.ecommerce.orquestrador.client;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Produto;

@Component
public class ProdutoClient {

    private final String URLbusca = "http://localhost:8081/ecommerce.produtos/catalogo";
    private final String URLatualizar = "http://localhost:8081/ecommerce.produtos/atualizar";

    // Buscar catálogo
    public List<Produto> buscarProdutos() {
        RestTemplate restTemplate = new RestTemplate();
        Produto[] response = restTemplate.getForObject(URLbusca, Produto[].class);
        return Arrays.asList(response);
    }

    // Atualizar produtos
    public List<Produto> atualizar(List<Produto> produtos) {

        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<Produto[]> response =
                    restTemplate.postForEntity(
                            URLatualizar,
                            produtos,
                            Produto[].class
                    );

            return Arrays.asList(response.getBody());

        } catch (Exception e) {
            return null;
        }
    }
}