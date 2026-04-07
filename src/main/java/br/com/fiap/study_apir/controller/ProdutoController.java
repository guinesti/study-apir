package br.com.fiap.study_apir.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.study_apir.model.Produto;
import br.com.fiap.study_apir.repository.RepositoryProdutoMockup;


// anotação para informar que é controller
@RestController
@RequestMapping("api/${api.version}/produtos")
public class ProdutoController {

    // vamos instanciar a classe repository para acessar os métodos
    // queremos que a controller use a classe - e dentro dessa variável nós poderemos chamar os métodos
    @Autowired
    private RepositoryProdutoMockup mockup;
    // criar método que responda as aplicações - CRUD
    
    // método POST
    // colocamos o responseEntity
    @PostMapping
    public ResponseEntity<Produto> create(@RequestBody Produto produto){
        return  ResponseEntity.status(HttpStatus.CREATED).body(mockup.create(produto)); //body é o texto que vamos retornar 
    }

    // método é GET
    // vamos alterar - recebe um id de produto >> Se recebermos 
    @GetMapping("/{id}") 
    public ResponseEntity<Produto> findById(@PathVariable Long id){
        return mockup
            .findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
      
    }

    // find all
    @GetMapping
    public ResponseEntity<List<Produto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK).body(mockup.findAll());            
    }

    // método PUT
    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody Produto produto){
        if(mockup.update(id, produto)) {
            return ResponseEntity.ok("Produto atualizado");
        } else {
            return ResponseEntity.notFound().build();
        }
        
    }
    

    // método DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(Long id){
        mockup.deleteById(id);
        return ResponseEntity.noContent().build();
    }


}
