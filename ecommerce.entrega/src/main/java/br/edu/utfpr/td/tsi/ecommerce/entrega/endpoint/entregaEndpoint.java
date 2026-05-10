package br.edu.utfpr.td.tsi.ecommerce.entrega.endpoint;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.utfpr.td.tsi.ecommerce.entrega.Model.Compra;
import br.edu.utfpr.td.tsi.ecommerce.entrega.Model.Entregador;

@RestController
@CrossOrigin
public class entregaEndpoint {

    @PostMapping(value = "/entrega", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEntrega(@RequestBody Compra request) {
        
        if (request.getEntregador() == null) {
            request.setEntregador(new Entregador());
        }

        // Preenche Entregador
        request.getEntregador().setId(1L);
        request.getEntregador().setNome("Paulo Entregas");
        request.getEntregador().setStatus("PENDENTE");
        
        System.out.println("Enviado para entrega para o entregador " + request.getEntregador().getNome());

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
}
