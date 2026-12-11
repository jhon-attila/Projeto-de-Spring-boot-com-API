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
    public Conteudo cadastrar(@RequestBody Conteudo conteudo){
        return conteudoService.cadastrar(conteudo);
    }
    //Deletar 

    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id){
        return "Deletando conteudo de id: "+ id;
    }
    //Alterar

    @PutMapping("/{id}")
    // Qual queremos atualizar
    // Conteudo atualizado
    public String alterar(@PathVariable Long id, @RequestBody Conteudo conteudo){
        String titulo = conteudo.getTitulo();
        return "Alterando conteudo de titulo para: "+ titulo;
    }
    //Buscar especifico

    //Variavel de caminho - Path varable
    @GetMapping("/{id}")
    public String buscarPorId(@PathVariable Long id){

        if(id < 100){
            return "Id menor que 100";
        }
        return "O id "+ id+ " não é permitido";
    }
}