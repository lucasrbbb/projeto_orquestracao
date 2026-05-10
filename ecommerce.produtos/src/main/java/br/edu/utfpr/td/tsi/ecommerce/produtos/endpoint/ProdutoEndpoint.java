package br.edu.utfpr.td.tsi.ecommerce.produtos.endpoint;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.edu.utfpr.td.tsi.ecommerce.produtos.model.Produto;

@RestController
@CrossOrigin
public class ProdutoEndpoint {

	@GetMapping(value = "/catalogo", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> carregarCatalogo() {
		List<Produto> produtos = criarProdutos();
		return ResponseEntity.status(HttpStatus.OK).body(produtos);
	}

	@PostMapping(value = "/atualizar", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<Produto>> atualizarProdutos(@RequestBody List<Produto> request) {
		
		for (Produto p : request) {
	        if (p.getId().equals("p001")) {
	            p.setQuantidadeEmEstoque(14);
	        }

	        if (p.getId().equals("p002")) {
	            p.setQuantidadeEmEstoque(48);
	        }
	    }
		
		System.out.println("Quantidade produtos atualizada com sucesso.");
		
		return ResponseEntity.status(HttpStatus.OK).body(request);
	}

	private List<Produto> criarProdutos() {
	    List<Produto> produtos = new ArrayList<Produto>();

	    Produto notebook = new Produto()
	            .id("p001")
	            .nome("Notebook Dell")
	            .urlImagem("https://cdn.awsli.com.br/600x450/2179/2179851/produto/346101469/notebook-dell-vostro-3401--8--6bdzezwqu6.png")
	            .preco(new BigDecimal("3500.00"))
	            .quantidadeEmEstoque(15);

	    Produto mouse = new Produto()
	            .id("p002")
	            .nome("Mouse Gamer")
	            .urlImagem("https://m.media-amazon.com/images/I/61LtuGzXeaL._AC_SL1500_.jpg")
	            .preco(new BigDecimal("120.00"))
	            .quantidadeEmEstoque(50);

	    Produto teclado = new Produto()
	            .id("p003")
	            .nome("Teclado Mecânico")
	            .urlImagem("https://m.media-amazon.com/images/I/71kr3WAj1FL._AC_SL1500_.jpg")
	            .preco(new BigDecimal("250.00"))
	            .quantidadeEmEstoque(30);

	    Produto monitor = new Produto()
	            .id("p004")
	            .nome("Monitor 24\"")
	            .urlImagem("https://m.media-amazon.com/images/I/71n7dXJ0B-L._AC_SL1500_.jpg")
	            .preco(new BigDecimal("900.00"))
	            .quantidadeEmEstoque(20);

	    Produto headset = new Produto()
	            .id("p005")
	            .nome("Headset Gamer")
	            .urlImagem("https://m.media-amazon.com/images/I/61CGHv6kmWL._AC_SL1500_.jpg")
	            .preco(new BigDecimal("180.00"))
	            .quantidadeEmEstoque(40);

	    produtos.add(notebook);
	    produtos.add(mouse);
	    produtos.add(teclado);
	    produtos.add(monitor);
	    produtos.add(headset);

	    return produtos;
	}

}
