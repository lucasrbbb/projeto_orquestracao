package br.edu.utfpr.td.tsi.ecommerce.cep;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class CepEndpoint {

	 @GetMapping(value = "/cep/{cep}", produces = MediaType.APPLICATION_JSON_VALUE)
	    public ResponseEntity<Cep> buscarCep(@PathVariable String cep) {

	        Cep resultado = new Cep();
	        resultado.setCep(cep);
	        resultado.setLogradouro("Rua Exemplo");
	        resultado.setBairro("Centro");
	        resultado.setCidade("Toledo");
	        resultado.setEstado("PR");

	        return ResponseEntity.ok(resultado);
	    }

}
