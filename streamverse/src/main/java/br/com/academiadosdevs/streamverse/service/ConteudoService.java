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

    public List<Conteudo> listar(){
        return conteudoRepository.findAll();
    }

    public Conteudo cadastrar(Conteudo conteudo){
  
        return conteudoRepository.save(conteudo);   
    }

    //atualizar
    public Conteudo atualizar(Long id, Conteudo dados){
        Conteudo conteudo = conteudoRepository.findById(id).orElse(null);
        if(conteudo ==  null){
            return null;
        }
        conteudo.setTitulo(dados.getTitulo());
        conteudo.setDescricao(dados.getDescricao());
        conteudo.setTipo(dados.getTipo());
        conteudo.setGenero(dados.getGenero());
        conteudo.setUrlCapa(dados.getUrlCapa());
        conteudo.setUrlBanner(dados.getUrlBanner());
        return conteudoRepository.save(conteudo);
    }
    //excluir
    public boolean excluir(Long id){
        if(!conteudoRepository.existsById(id)){
            return false;
        }
        conteudoRepository.deleteById(id);
        return true;
        
    }

    public Conteudo buscarPorId(Long id){
        return conteudoRepository.findById(id).orElse(null);
    }
}
