package br.com.academiadosdevs.streamverse.controller;
import org.springframework.web.bind.annotation.RestController;
import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.service.ConteudoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@RequestMapping("/conteudos")   
@RestController 
public class ConteudoController {
    private final ConteudoService conteudoService;

    public ConteudoController(ConteudoService conteudoService) {
        this.conteudoService = conteudoService;
    }

    //Endpoits
    //Buscar

    //Pega todos os conteudos e lista
    @GetMapping
    public List<Conteudo> listar(){
        return conteudoService.listar();
    }
    //Cadastro conteudo

    @PostMapping 
    //JSON no corpo da requisição
    public ResponseEntity<Conteudo> cadastrar(@RequestBody Conteudo conteudo){
        Conteudo salvo = conteudoService.cadastrar(conteudo);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        
    }
    //Deletar 

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        boolean excluido = conteudoService.excluir(id);
        if(!excluido){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    //Alterar

    @PutMapping("/{id}")
    // Qual queremos atualizar
    // Conteudo atualizado
    public ResponseEntity<Conteudo> alterar(@PathVariable Long id, @RequestBody Conteudo conteudo){
        Conteudo atualizado = conteudoService.atualizar(id, conteudo);
        if( atualizado == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(atualizado);
    }
    //Buscar especifico

    //Variavel de caminho - Path varable
    @GetMapping("/{id}")
    public ResponseEntity<Conteudo> buscarPorId(@PathVariable Long id){
        Conteudo conteudo = conteudoService.buscarPorId(id);
        if(conteudo == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(conteudo);
        
    }
}