
package br.com.academiadosdevs.streamverse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.academiadosdevs.streamverse.model.Video;
import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findByConteudoIdOrderByTemporadaAscNumeroAsc(Long conteudoId);
}
