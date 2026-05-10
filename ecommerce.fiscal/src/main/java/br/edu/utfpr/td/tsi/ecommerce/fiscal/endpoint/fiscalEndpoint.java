package br.edu.utfpr.td.tsi.ecommerce.fiscal.endpoint;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.edu.utfpr.td.tsi.ecommerce.fiscal.Model.Compra;
import br.edu.utfpr.td.tsi.ecommerce.fiscal.Model.NFe;

@RestController
@CrossOrigin
public class fiscalEndpoint {

    @PostMapping(value = "/fiscal", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Compra> enviarEmail(@RequestBody Compra request) {

        System.out.println("Nota emitida com sucesso: " + request.getCliente().getNome());
        
        if (request.getNfe() == null) {
            request.setNfe(new NFe());
        }

        // Preenche NFe
        request.getNfe().setId(1L);
        request.getNfe().setNumero("NF-0001");
        request.getNfe().setChaveAcesso("CHAVE-" + System.currentTimeMillis());
        request.getNfe().setDataEmissao(LocalDateTime.now());
        request.getNfe().setStatus("EMITIDA");

        // calcula valor total simples
        double total = request.getProdutos()
                .stream()
                .mapToDouble(p -> p.getPreco().doubleValue())
                .sum();

        request.getNfe().setValorTotal(total);

        return ResponseEntity.status(HttpStatus.OK).body(request);
    }
}
