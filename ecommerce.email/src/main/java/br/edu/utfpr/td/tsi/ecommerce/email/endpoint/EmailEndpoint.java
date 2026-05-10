package br.edu.utfpr.td.tsi.ecommerce.email.endpoint;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.utfpr.td.tsi.ecommerce.email.Model.Compra;

@RestController
@CrossOrigin
public class EmailEndpoint {

    @PostMapping(value = "/compra", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmailCompra(@RequestBody Compra request) {

        System.out.println("Email enviado compra para: " + request.getCliente().getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
    
    @PostMapping(value = "/pagamento", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmailPagamento(@RequestBody Compra request) {

        System.out.println("Email enviado pagamento para: " + request.getCliente().getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
    
    @PostMapping(value = "/nota", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmailNota(@RequestBody Compra request) {

        System.out.println("Email nota enviado para: " + request.getCliente().getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
    
    @PostMapping(value = "/entrega", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmailEntrega(@RequestBody Compra request) {

        System.out.println("Email entrega enviado para: " + request.getCliente().getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
}
