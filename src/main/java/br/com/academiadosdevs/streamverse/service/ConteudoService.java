package br.com.academiadosdevs.streamverse.service;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.repository.ConteudoRepository;

@Service 
public class ConteudoService {
    private final ConteudoRepository conteudoRepository;

    public ConteudoService(ConteudoRepository conteudoRepository) {
        this.conteudoRepository = conteudoRepository;
    }

    //Listar() -> Repository e vai pedir para listar
    public List<Conteudo> listar(){
        // retorna uma lista de objetos do tipo conteudo
        return conteudoRepository.findAll();
    }

    //Cadastrar() -> Repository e vai pedir para cadastrar
    public Conteudo cadastrar(Conteudo conteudo){
        // pedir para o repositrory cadastrar
        // retorno o objeto cadastrado
        return conteudoRepository.save(conteudo);
        
    }
}
