package br.edu.utfpr.td.tsi.ecommerce.orquestrador.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import br.edu.utfpr.td.tsi.ecommerce.orquestrador.dto.Compra;

@Component
public class EmailClient {

	 private final RestTemplate restTemplate = new RestTemplate();

	    private boolean enviar(Compra compra, String url) {
	        try {
	            ResponseEntity<Compra> response =
	                    restTemplate.postForEntity(url, compra, Compra.class);

	            return response.getStatusCode().is2xxSuccessful();

	        } catch (Exception e) {
	            return false;
	        }
	    }
	    
	    
	    private final String URL_COMPRA = "http://localhost:8084/ecommerce.email/compra";
	    private final String URL_PAGAMENTO = "http://localhost:8084/ecommerce.email/pagamento";
	    private final String URL_NOTA = "http://localhost:8084/ecommerce.email/nota";
	    private final String URL_ENTREGA = "http://localhost:8084/ecommerce.email/entrega";

	    public boolean enviarEmailCompra(Compra compra) {
	        return enviar(compra, URL_COMPRA);
	    }

	    public boolean enviarEmailPagamento(Compra compra) {
	        return enviar(compra, URL_PAGAMENTO);
	    }

	    public boolean enviarEmailNota(Compra compra) {
	        return enviar(compra, URL_NOTA);
	    }

	    public boolean enviarEmailEntrega(Compra compra) {
	        return enviar(compra, URL_ENTREGA);
	    }
}
