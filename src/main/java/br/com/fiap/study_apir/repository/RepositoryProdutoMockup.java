package br.com.fiap.study_apir.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.fiap.study_apir.model.Produto;

public class RepositoryProdutoMockup {
// simular um banco de dados da entidade Produto
    private List<Produto> produtos = new ArrayList<>();

    // criando construtor 
    public RepositoryProdutoMockup() {
        Produto produto = new Produto();
        produto.setId(1L); // número 1 com L para interpretar como Long e não como Integer
        produto.setNome("maça");

        produtos.add(produto);
    }

    

    // retornar os produtos que estão na lista
    public List<Produto> findAll(){
        return produtos;
    }

    
// não queremos que retorne produto - queremos que possa retornar um produto
    public Optional<Produto> findById(Long id){
        return produtos.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst();
    }
}