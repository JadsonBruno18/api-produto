package github.jadsonbruno18.api_produtos.service;

import github.jadsonbruno18.api_produtos.model.Produto;
import github.jadsonbruno18.api_produtos.provider.MercadoLivreProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // cria um construtor automaticamente para atrubtos final
public class BuscaService {

    private final MercadoLivreProvider mercadoLivreProvider;

    public List<Produto> buscar(String termo){
        return mercadoLivreProvider.buscar(termo);

    }
}
