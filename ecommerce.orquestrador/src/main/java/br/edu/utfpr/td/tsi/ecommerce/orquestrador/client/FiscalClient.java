package br.edu.utfpr.td.tsi.ecommerce.orquestrador.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Compra;

@Component
public class FiscalClient {

    private final String URL = "http://localhost:8086/ecommerce.fiscal/fiscal";

    public Compra emitirNota(Compra compra) {

        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<Compra> response =
                    restTemplate.postForEntity(URL, compra, Compra.class);

            return response.getBody();

        } catch (Exception e) {
            return null;
        }
    }
}
