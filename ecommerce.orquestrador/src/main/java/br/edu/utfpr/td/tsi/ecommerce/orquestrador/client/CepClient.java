package br.edu.utfpr.td.tsi.ecommerce.orquestrador.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Cep;

@Component
public class CepClient {

    private final String URL = "http://localhost:8083/ecommerce.cep/cep/{cep}";

    public Cep buscarCEP(String cep) {
        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(URL, Cep.class, cep);
    }
}
