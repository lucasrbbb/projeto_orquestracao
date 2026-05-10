package br.edu.utfpr.td.tsi.ecommerce.pagamento.endpoint;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.utfpr.td.tsi.ecommerce.pagamento.Model.Compra;

@RestController
@CrossOrigin
public class pagamentoEndpoint {

    @PostMapping(value = "/pagamento", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmail(@RequestBody Compra request) {

        System.out.println("Pagamento realizado com sucesso: " + request.getCliente().getNome());
        
        request.getPagamento().setStatus("Processado");

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
}
