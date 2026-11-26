package github.jadsonbruno18.api_produtos.controller;

import github.jadsonbruno18.api_produtos.model.Produto;
import github.jadsonbruno18.api_produtos.service.BuscaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoController {
    private final BuscaService buscaService;

    @GetMapping("/buscar")
    public List<Produto> buscar(@RequestParam String termo){
        return buscaService.buscar(termo);
    }
}
