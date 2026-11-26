package github.jadsonbruno18.api_produtos.provider;

import github.jadsonbruno18.api_produtos.model.Produto;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.fasterxml.jackson.databind.JsonNode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class MercadoLivreProvider {

    private final RestClient restClient =
            RestClient.create("https://api.mercadolibre.com");

    public List<Produto> buscar(String termo) {

        JsonNode resposta = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/sites/MLB/search")
                        .queryParam("q", termo)
                        .build())
                .retrieve()
                .body(JsonNode.class);

        List<Produto> produtos = new ArrayList<>();

        JsonNode resultados = resposta.path("results");

        for (JsonNode item : resultados) {

            Produto produto = new Produto();

            produto.setNome(item.path("title").asText());
            produto.setPreco(
                    new BigDecimal(item.path("price").asText())
            );
            produto.setPlataforma("Mercado Livre");
            produto.setLink(item.path("permalink").asText());
            produto.setImagem(item.path("thumbnail").asText());

            produtos.add(produto);
        }

        return produtos;
    }
}
