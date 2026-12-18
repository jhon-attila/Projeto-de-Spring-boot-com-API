package br.com.academiadosdevs.streamverse;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import br.com.academiadosdevs.streamverse.model.Conteudo;
import br.com.academiadosdevs.streamverse.model.TipoConteudo;
import br.com.academiadosdevs.streamverse.model.Video;
import br.com.academiadosdevs.streamverse.repository.ConteudoRepository;
import br.com.academiadosdevs.streamverse.repository.VideoRepository;

// Cadastra os conteúdos e os vídeos de exemplo quando a API sobe.
// Só cadastra se o banco ainda não tiver nenhum conteúdo.
// As imagens ficam na pasta imagens do front.
@Component
public class DadosDeExemplo implements CommandLineRunner {

    private final ConteudoRepository conteudoRepository;
    private final VideoRepository videoRepository;

    public DadosDeExemplo(ConteudoRepository conteudoRepository, VideoRepository videoRepository) {
        this.conteudoRepository = conteudoRepository;
        this.videoRepository = videoRepository;
    }

    @Override
    public void run(String... args) {
        if (conteudoRepository.count() > 0) {
            return;
        }

        // Filme: A Volta dos que Não Foram
        Conteudo voltaDosQueNaoForam = new Conteudo();
        voltaDosQueNaoForam.setTitulo("A Volta dos que Não Foram");
        voltaDosQueNaoForam.setDescricao("Depois de vinte anos sem sair da cidade, dois irmãos retornam ao lugar de onde nunca partiram. A estrada é longa. A distância, nenhuma.");
        voltaDosQueNaoForam.setTipo(TipoConteudo.FILME);
        voltaDosQueNaoForam.setGenero("Sátira · Drama");
        voltaDosQueNaoForam.setUrlCapa("imagens/road-film.jpg");
        voltaDosQueNaoForam.setUrlBanner("imagens/road-film.jpg");
        conteudoRepository.save(voltaDosQueNaoForam);

        // Filme: A Volta dos que Não Foram · vídeo
        Video voltaDosQueNaoForamVideo = new Video();
        voltaDosQueNaoForamVideo.setTitulo("A Volta dos que Não Foram");
        voltaDosQueNaoForamVideo.setUrlYoutube("https://www.youtube.com/watch?v=aqz-KE-bpKQ");
        voltaDosQueNaoForamVideo.setConteudo(voltaDosQueNaoForam);
        videoRepository.save(voltaDosQueNaoForamVideo);

        // Filme: A Trança do Rei Careca
        Conteudo trancaDoReiCareca = new Conteudo();
        trancaDoReiCareca.setTitulo("A Trança do Rei Careca");
        trancaDoReiCareca.setDescricao("O trono está por um fio. Quando a trança real desaparece, um monarca sem cabelos precisa descobrir quem ousou cortar sua linhagem.");
        trancaDoReiCareca.setTipo(TipoConteudo.FILME);
        trancaDoReiCareca.setGenero("Sátira · Drama histórico");
        trancaDoReiCareca.setUrlCapa("imagens/rei-careca.jpg");
        trancaDoReiCareca.setUrlBanner("imagens/rei-careca.jpg");
        conteudoRepository.save(trancaDoReiCareca);

        // Filme: A Trança do Rei Careca · vídeo
        Video trancaDoReiCarecaVideo = new Video();
        trancaDoReiCarecaVideo.setTitulo("A Trança do Rei Careca");
        trancaDoReiCarecaVideo.setUrlYoutube("https://www.youtube.com/watch?v=eRsGyueVLvQ");
        trancaDoReiCarecaVideo.setConteudo(trancaDoReiCareca);
        videoRepository.save(trancaDoReiCarecaVideo);

        // Filme: Poeira em Alto Mar
        Conteudo poeiraEmAltoMar = new Conteudo();
        poeiraEmAltoMar.setTitulo("Poeira em Alto Mar");
        poeiraEmAltoMar.setDescricao("A mil quilômetros da costa, uma capitã enfrenta uma tempestade de poeira. Sem terra à vista e sem um pano úmido, a tripulação precisa acertar as contas com o que varreu para debaixo do convés.");
        poeiraEmAltoMar.setTipo(TipoConteudo.FILME);
        poeiraEmAltoMar.setGenero("Sátira · Suspense");
        poeiraEmAltoMar.setUrlCapa("imagens/poeira-mar.jpg");
        poeiraEmAltoMar.setUrlBanner("imagens/poeira-mar.jpg");
        conteudoRepository.save(poeiraEmAltoMar);

        // Filme: Poeira em Alto Mar · vídeo
        Video poeiraEmAltoMarVideo = new Video();
        poeiraEmAltoMarVideo.setTitulo("Poeira em Alto Mar");
        poeiraEmAltoMarVideo.setUrlYoutube("https://www.youtube.com/watch?v=R6MlUcmOul8");
        poeiraEmAltoMarVideo.setConteudo(poeiraEmAltoMar);
        videoRepository.save(poeiraEmAltoMarVideo);

        // Filme: A Ida dos que Não Vieram
        Conteudo idaDosQueNaoVieram = new Conteudo();
        idaDosQueNaoVieram.setTitulo("A Ida dos que Não Vieram");
        idaDosQueNaoVieram.setDescricao("Uma cidade se despede de visitantes que nunca chegaram. Uma investigadora segue os rastros de uma ausência e descobre que o último a sair também não estava lá.");
        idaDosQueNaoVieram.setTipo(TipoConteudo.FILME);
        idaDosQueNaoVieram.setGenero("Sátira · Mistério");
        idaDosQueNaoVieram.setUrlCapa("imagens/series.jpg");
        idaDosQueNaoVieram.setUrlBanner("imagens/series.jpg");
        conteudoRepository.save(idaDosQueNaoVieram);

        // Filme: A Ida dos que Não Vieram · vídeo
        Video idaDosQueNaoVieramVideo = new Video();
        idaDosQueNaoVieramVideo.setTitulo("A Ida dos que Não Vieram");
        idaDosQueNaoVieramVideo.setUrlYoutube("https://www.youtube.com/watch?v=TLkA0RELQ1g");
        idaDosQueNaoVieramVideo.setConteudo(idaDosQueNaoVieram);
        videoRepository.save(idaDosQueNaoVieramVideo);

        // Filme: O Mudo que Gritou Alto
        Conteudo mudoQueGritouAlto = new Conteudo();
        mudoQueGritouAlto.setTitulo("O Mudo que Gritou Alto");
        mudoQueGritouAlto.setDescricao("A única testemunha não disse uma palavra. Mesmo assim, seu depoimento acordou a cidade inteira. Agora, um tribunal precisa ouvir o silêncio antes que ele faça mais barulho.");
        mudoQueGritouAlto.setTipo(TipoConteudo.FILME);
        mudoQueGritouAlto.setGenero("Sátira · Suspense jurídico");
        mudoQueGritouAlto.setUrlCapa("imagens/mudo-gritou.jpg");
        mudoQueGritouAlto.setUrlBanner("imagens/mudo-gritou.jpg");
        conteudoRepository.save(mudoQueGritouAlto);

        // Filme: O Mudo que Gritou Alto · vídeo
        Video mudoQueGritouAltoVideo = new Video();
        mudoQueGritouAltoVideo.setTitulo("O Mudo que Gritou Alto");
        mudoQueGritouAltoVideo.setUrlYoutube("https://www.youtube.com/watch?v=WhWc3b3KhnY");
        mudoQueGritouAltoVideo.setConteudo(mudoQueGritouAlto);
        videoRepository.save(mudoQueGritouAltoVideo);

        // Filme: A Trança da Vovó Careca
        Conteudo trancaDaVovoCareca = new Conteudo();
        trancaDaVovoCareca.setTitulo("A Trança da Vovó Careca");
        trancaDaVovoCareca.setDescricao("Uma herança sem testamento. Uma trança sem dona. Quando o único fio de verdade desaparece, Dona Norma precisa encarar os segredos de uma família que não tem um cabelo de inocente.");
        trancaDaVovoCareca.setTipo(TipoConteudo.FILME);
        trancaDaVovoCareca.setGenero("Sátira · Suspense");
        trancaDaVovoCareca.setUrlCapa("imagens/tranca-vovo.jpg");
        trancaDaVovoCareca.setUrlBanner("imagens/tranca-vovo.jpg");
        conteudoRepository.save(trancaDaVovoCareca);

        // Filme: A Trança da Vovó Careca · vídeo
        Video trancaDaVovoCarecaVideo = new Video();
        trancaDaVovoCarecaVideo.setTitulo("A Trança da Vovó Careca");
        trancaDaVovoCarecaVideo.setUrlYoutube("https://www.youtube.com/watch?v=Y-rmzh0PI3c");
        trancaDaVovoCarecaVideo.setConteudo(trancaDaVovoCareca);
        videoRepository.save(trancaDaVovoCarecaVideo);

        // Filme: Além do Horizonte
        Conteudo alemDoHorizonte = new Conteudo();
        alemDoHorizonte.setTitulo("Além do Horizonte");
        alemDoHorizonte.setDescricao("Em uma missão sem volta, uma astronauta descobre que a maior distância não está entre as estrelas, mas entre o que deixamos e o que buscamos.");
        alemDoHorizonte.setTipo(TipoConteudo.FILME);
        alemDoHorizonte.setGenero("Ficção científica");
        alemDoHorizonte.setUrlCapa("imagens/horizon.jpg");
        alemDoHorizonte.setUrlBanner("imagens/horizon.jpg");
        conteudoRepository.save(alemDoHorizonte);

        // Filme: Além do Horizonte · vídeo
        Video alemDoHorizonteVideo = new Video();
        alemDoHorizonteVideo.setTitulo("Além do Horizonte");
        alemDoHorizonteVideo.setUrlYoutube("https://www.youtube.com/watch?v=mN0zPOpADL4");
        alemDoHorizonteVideo.setConteudo(alemDoHorizonte);
        videoRepository.save(alemDoHorizonteVideo);

        // Filme: A Última Estrada
        Conteudo ultimaEstrada = new Conteudo();
        ultimaEstrada.setTitulo("A Última Estrada");
        ultimaEstrada.setDescricao("Uma estrada, duas vidas e tudo aquilo que ficou por dizer. Uma viagem inesperada pelo coração do deserto.");
        ultimaEstrada.setTipo(TipoConteudo.FILME);
        ultimaEstrada.setGenero("Drama");
        ultimaEstrada.setUrlCapa("imagens/road-film.jpg");
        ultimaEstrada.setUrlBanner("imagens/road-film.jpg");
        conteudoRepository.save(ultimaEstrada);

        // Filme: A Última Estrada · vídeo
        Video ultimaEstradaVideo = new Video();
        ultimaEstradaVideo.setTitulo("A Última Estrada");
        ultimaEstradaVideo.setUrlYoutube("https://www.youtube.com/watch?v=PVGeM40dABA");
        ultimaEstradaVideo.setConteudo(ultimaEstrada);
        videoRepository.save(ultimaEstradaVideo);

        // Filme: Dias de Sol
        Conteudo diasDeSol = new Conteudo();
        diasDeSol.setTitulo("Dias de Sol");
        diasDeSol.setDescricao("Em uma pequena cidade à beira-mar, dois desconhecidos encontram um verão que muda a maneira de olhar para o mundo.");
        diasDeSol.setTipo(TipoConteudo.FILME);
        diasDeSol.setGenero("Romance");
        diasDeSol.setUrlCapa("imagens/scene-1.jpg");
        diasDeSol.setUrlBanner("imagens/scene-1.jpg");
        conteudoRepository.save(diasDeSol);

        // Filme: Dias de Sol · vídeo
        Video diasDeSolVideo = new Video();
        diasDeSolVideo.setTitulo("Dias de Sol");
        diasDeSolVideo.setUrlYoutube("https://www.youtube.com/watch?v=_cMxraX_5RE");
        diasDeSolVideo.setConteudo(diasDeSol);
        videoRepository.save(diasDeSolVideo);

        // Filme: Azul Profundo
        Conteudo azulProfundo = new Conteudo();
        azulProfundo.setTitulo("Azul Profundo");
        azulProfundo.setDescricao("Uma jornada extraordinária pelas histórias silenciosas e pela vida imensa que habita nossos oceanos.");
        azulProfundo.setTipo(TipoConteudo.FILME);
        azulProfundo.setGenero("Natureza");
        azulProfundo.setUrlCapa("imagens/scene-2.jpg");
        azulProfundo.setUrlBanner("imagens/scene-2.jpg");
        conteudoRepository.save(azulProfundo);

        // Filme: Azul Profundo · vídeo
        Video azulProfundoVideo = new Video();
        azulProfundoVideo.setTitulo("Azul Profundo");
        azulProfundoVideo.setUrlYoutube("https://www.youtube.com/watch?v=UXqq0ZvbOnk");
        azulProfundoVideo.setConteudo(azulProfundo);
        videoRepository.save(azulProfundoVideo);

        // Anime: Onde o Vento Nos Leva
        Conteudo ondeOVentoNosLeva = new Conteudo();
        ondeOVentoNosLeva.setTitulo("Onde o Vento Nos Leva");
        ondeOVentoNosLeva.setDescricao("Entre trens, encontros e cidades que guardam segredos, Hana embarca em uma jornada para descobrir o lugar a que realmente pertence.");
        ondeOVentoNosLeva.setTipo(TipoConteudo.ANIME);
        ondeOVentoNosLeva.setGenero("Drama · Fantasia");
        ondeOVentoNosLeva.setUrlCapa("imagens/anime.jpg");
        ondeOVentoNosLeva.setUrlBanner("imagens/anime.jpg");
        conteudoRepository.save(ondeOVentoNosLeva);

        // Anime: Onde o Vento Nos Leva · Episódio 1
        Video ondeOVentoNosLevaEp1 = new Video();
        ondeOVentoNosLevaEp1.setTitulo("Episódio 1");
        ondeOVentoNosLevaEp1.setTemporada(1);
        ondeOVentoNosLevaEp1.setNumero(1);
        ondeOVentoNosLevaEp1.setUrlYoutube("https://www.youtube.com/watch?v=aqz-KE-bpKQ");
        ondeOVentoNosLevaEp1.setFimAberturaSegundos(20);
        ondeOVentoNosLevaEp1.setConteudo(ondeOVentoNosLeva);
        videoRepository.save(ondeOVentoNosLevaEp1);

        // Anime: Onde o Vento Nos Leva · Episódio 2
        Video ondeOVentoNosLevaEp2 = new Video();
        ondeOVentoNosLevaEp2.setTitulo("Episódio 2");
        ondeOVentoNosLevaEp2.setTemporada(1);
        ondeOVentoNosLevaEp2.setNumero(2);
        ondeOVentoNosLevaEp2.setUrlYoutube("https://www.youtube.com/watch?v=eRsGyueVLvQ");
        ondeOVentoNosLevaEp2.setFimAberturaSegundos(20);
        ondeOVentoNosLevaEp2.setConteudo(ondeOVentoNosLeva);
        videoRepository.save(ondeOVentoNosLevaEp2);

        // Anime: Onde o Vento Nos Leva · Episódio 3
        Video ondeOVentoNosLevaEp3 = new Video();
        ondeOVentoNosLevaEp3.setTitulo("Episódio 3");
        ondeOVentoNosLevaEp3.setTemporada(1);
        ondeOVentoNosLevaEp3.setNumero(3);
        ondeOVentoNosLevaEp3.setUrlYoutube("https://www.youtube.com/watch?v=R6MlUcmOul8");
        ondeOVentoNosLevaEp3.setFimAberturaSegundos(20);
        ondeOVentoNosLevaEp3.setConteudo(ondeOVentoNosLeva);
        videoRepository.save(ondeOVentoNosLevaEp3);

        // Anime: Lâmina de Outono
        Conteudo laminaDeOutono = new Conteudo();
        laminaDeOutono.setTitulo("Lâmina de Outono");
        laminaDeOutono.setDescricao("Sob as folhas vermelhas de um reino esquecido, um jovem guardião enfrenta o peso de uma promessa.");
        laminaDeOutono.setTipo(TipoConteudo.ANIME);
        laminaDeOutono.setGenero("Ação · Aventura");
        laminaDeOutono.setUrlCapa("imagens/scene-3.jpg");
        laminaDeOutono.setUrlBanner("imagens/scene-3.jpg");
        conteudoRepository.save(laminaDeOutono);

        // Anime: Lâmina de Outono · Episódio 1
        Video laminaDeOutonoEp1 = new Video();
        laminaDeOutonoEp1.setTitulo("Episódio 1");
        laminaDeOutonoEp1.setTemporada(1);
        laminaDeOutonoEp1.setNumero(1);
        laminaDeOutonoEp1.setUrlYoutube("https://www.youtube.com/watch?v=TLkA0RELQ1g");
        laminaDeOutonoEp1.setFimAberturaSegundos(20);
        laminaDeOutonoEp1.setConteudo(laminaDeOutono);
        videoRepository.save(laminaDeOutonoEp1);

        // Anime: Lâmina de Outono · Episódio 2
        Video laminaDeOutonoEp2 = new Video();
        laminaDeOutonoEp2.setTitulo("Episódio 2");
        laminaDeOutonoEp2.setTemporada(1);
        laminaDeOutonoEp2.setNumero(2);
        laminaDeOutonoEp2.setUrlYoutube("https://www.youtube.com/watch?v=WhWc3b3KhnY");
        laminaDeOutonoEp2.setFimAberturaSegundos(20);
        laminaDeOutonoEp2.setConteudo(laminaDeOutono);
        videoRepository.save(laminaDeOutonoEp2);

        // Anime: Lâmina de Outono · Episódio 3
        Video laminaDeOutonoEp3 = new Video();
        laminaDeOutonoEp3.setTitulo("Episódio 3");
        laminaDeOutonoEp3.setTemporada(1);
        laminaDeOutonoEp3.setNumero(3);
        laminaDeOutonoEp3.setUrlYoutube("https://www.youtube.com/watch?v=Y-rmzh0PI3c");
        laminaDeOutonoEp3.setFimAberturaSegundos(20);
        laminaDeOutonoEp3.setConteudo(laminaDeOutono);
        videoRepository.save(laminaDeOutonoEp3);

        // Anime: O Jardim Suspenso
        Conteudo jardimSuspenso = new Conteudo();
        jardimSuspenso.setTitulo("O Jardim Suspenso");
        jardimSuspenso.setDescricao("Uma menina encontra um jardim entre as nuvens e a chave para um mundo que desapareceu.");
        jardimSuspenso.setTipo(TipoConteudo.ANIME);
        jardimSuspenso.setGenero("Fantasia");
        jardimSuspenso.setUrlCapa("imagens/scene-4.jpg");
        jardimSuspenso.setUrlBanner("imagens/scene-4.jpg");
        conteudoRepository.save(jardimSuspenso);

        // Anime: O Jardim Suspenso · vídeo
        Video jardimSuspensoVideo = new Video();
        jardimSuspensoVideo.setTitulo("O Jardim Suspenso");
        jardimSuspensoVideo.setUrlYoutube("https://www.youtube.com/watch?v=mN0zPOpADL4");
        jardimSuspensoVideo.setConteudo(jardimSuspenso);
        videoRepository.save(jardimSuspensoVideo);

        // Anime: Depois da Chuva
        Conteudo depoisDaChuva = new Conteudo();
        depoisDaChuva.setTitulo("Depois da Chuva");
        depoisDaChuva.setDescricao("Nas ruas de uma cidade que nunca dorme, cada chuva traz de volta uma memória perdida.");
        depoisDaChuva.setTipo(TipoConteudo.ANIME);
        depoisDaChuva.setGenero("Mistério · Drama");
        depoisDaChuva.setUrlCapa("imagens/scene-5.jpg");
        depoisDaChuva.setUrlBanner("imagens/scene-5.jpg");
        conteudoRepository.save(depoisDaChuva);

        // Anime: Depois da Chuva · Episódio 1
        Video depoisDaChuvaEp1 = new Video();
        depoisDaChuvaEp1.setTitulo("Episódio 1");
        depoisDaChuvaEp1.setTemporada(1);
        depoisDaChuvaEp1.setNumero(1);
        depoisDaChuvaEp1.setUrlYoutube("https://www.youtube.com/watch?v=PVGeM40dABA");
        depoisDaChuvaEp1.setFimAberturaSegundos(20);
        depoisDaChuvaEp1.setConteudo(depoisDaChuva);
        videoRepository.save(depoisDaChuvaEp1);

        // Anime: Depois da Chuva · Episódio 2
        Video depoisDaChuvaEp2 = new Video();
        depoisDaChuvaEp2.setTitulo("Episódio 2");
        depoisDaChuvaEp2.setTemporada(1);
        depoisDaChuvaEp2.setNumero(2);
        depoisDaChuvaEp2.setUrlYoutube("https://www.youtube.com/watch?v=_cMxraX_5RE");
        depoisDaChuvaEp2.setFimAberturaSegundos(20);
        depoisDaChuvaEp2.setConteudo(depoisDaChuva);
        videoRepository.save(depoisDaChuvaEp2);

        // Anime: Depois da Chuva · Episódio 3
        Video depoisDaChuvaEp3 = new Video();
        depoisDaChuvaEp3.setTitulo("Episódio 3");
        depoisDaChuvaEp3.setTemporada(1);
        depoisDaChuvaEp3.setNumero(3);
        depoisDaChuvaEp3.setUrlYoutube("https://www.youtube.com/watch?v=UXqq0ZvbOnk");
        depoisDaChuvaEp3.setFimAberturaSegundos(20);
        depoisDaChuvaEp3.setConteudo(depoisDaChuva);
        videoRepository.save(depoisDaChuvaEp3);

        // Série: Maré Silenciosa
        Conteudo mareSilenciosa = new Conteudo();
        mareSilenciosa.setTitulo("Maré Silenciosa");
        mareSilenciosa.setDescricao("O desaparecimento de uma jovem leva uma investigadora de volta à sua cidade natal. À medida que a maré recua, segredos antigos vêm à superfície.");
        mareSilenciosa.setTipo(TipoConteudo.SERIE);
        mareSilenciosa.setGenero("Mistério · Drama");
        mareSilenciosa.setUrlCapa("imagens/series.jpg");
        mareSilenciosa.setUrlBanner("imagens/series.jpg");
        conteudoRepository.save(mareSilenciosa);

        // Série: Maré Silenciosa · Episódio 1
        Video mareSilenciosaEp1 = new Video();
        mareSilenciosaEp1.setTitulo("Episódio 1");
        mareSilenciosaEp1.setTemporada(1);
        mareSilenciosaEp1.setNumero(1);
        mareSilenciosaEp1.setUrlYoutube("https://www.youtube.com/watch?v=aqz-KE-bpKQ");
        mareSilenciosaEp1.setFimAberturaSegundos(20);
        mareSilenciosaEp1.setConteudo(mareSilenciosa);
        videoRepository.save(mareSilenciosaEp1);

        // Série: Maré Silenciosa · Episódio 2
        Video mareSilenciosaEp2 = new Video();
        mareSilenciosaEp2.setTitulo("Episódio 2");
        mareSilenciosaEp2.setTemporada(1);
        mareSilenciosaEp2.setNumero(2);
        mareSilenciosaEp2.setUrlYoutube("https://www.youtube.com/watch?v=eRsGyueVLvQ");
        mareSilenciosaEp2.setFimAberturaSegundos(20);
        mareSilenciosaEp2.setConteudo(mareSilenciosa);
        videoRepository.save(mareSilenciosaEp2);

        // Série: Maré Silenciosa · Episódio 3
        Video mareSilenciosaEp3 = new Video();
        mareSilenciosaEp3.setTitulo("Episódio 3");
        mareSilenciosaEp3.setTemporada(1);
        mareSilenciosaEp3.setNumero(3);
        mareSilenciosaEp3.setUrlYoutube("https://www.youtube.com/watch?v=R6MlUcmOul8");
        mareSilenciosaEp3.setFimAberturaSegundos(20);
        mareSilenciosaEp3.setConteudo(mareSilenciosa);
        videoRepository.save(mareSilenciosaEp3);

        // Série: Arquivo Zero
        Conteudo arquivoZero = new Conteudo();
        arquivoZero.setTitulo("Arquivo Zero");
        arquivoZero.setDescricao("Um arquivo sem nome. Uma investigação sem respostas. Um detetive que não pode mais confiar na própria memória.");
        arquivoZero.setTipo(TipoConteudo.SERIE);
        arquivoZero.setGenero("Suspense");
        arquivoZero.setUrlCapa("imagens/scene-6.jpg");
        arquivoZero.setUrlBanner("imagens/scene-6.jpg");
        conteudoRepository.save(arquivoZero);

        // Série: Arquivo Zero · Episódio 1
        Video arquivoZeroEp1 = new Video();
        arquivoZeroEp1.setTitulo("Episódio 1");
        arquivoZeroEp1.setTemporada(1);
        arquivoZeroEp1.setNumero(1);
        arquivoZeroEp1.setUrlYoutube("https://www.youtube.com/watch?v=TLkA0RELQ1g");
        arquivoZeroEp1.setFimAberturaSegundos(20);
        arquivoZeroEp1.setConteudo(arquivoZero);
        videoRepository.save(arquivoZeroEp1);

        // Série: Arquivo Zero · Episódio 2
        Video arquivoZeroEp2 = new Video();
        arquivoZeroEp2.setTitulo("Episódio 2");
        arquivoZeroEp2.setTemporada(1);
        arquivoZeroEp2.setNumero(2);
        arquivoZeroEp2.setUrlYoutube("https://www.youtube.com/watch?v=WhWc3b3KhnY");
        arquivoZeroEp2.setFimAberturaSegundos(20);
        arquivoZeroEp2.setConteudo(arquivoZero);
        videoRepository.save(arquivoZeroEp2);

        // Série: Arquivo Zero · Episódio 3
        Video arquivoZeroEp3 = new Video();
        arquivoZeroEp3.setTitulo("Episódio 3");
        arquivoZeroEp3.setTemporada(1);
        arquivoZeroEp3.setNumero(3);
        arquivoZeroEp3.setUrlYoutube("https://www.youtube.com/watch?v=Y-rmzh0PI3c");
        arquivoZeroEp3.setFimAberturaSegundos(20);
        arquivoZeroEp3.setConteudo(arquivoZero);
        videoRepository.save(arquivoZeroEp3);

        // Série: Órbita
        Conteudo orbita = new Conteudo();
        orbita.setTitulo("Órbita");
        orbita.setDescricao("Uma tripulação isolada recebe um sinal da Terra. O problema é que a Terra já não existe.");
        orbita.setTipo(TipoConteudo.SERIE);
        orbita.setGenero("Ficção científica");
        orbita.setUrlCapa("imagens/scene-7.jpg");
        orbita.setUrlBanner("imagens/scene-7.jpg");
        conteudoRepository.save(orbita);

        // Série: Órbita · Episódio 1
        Video orbitaEp1 = new Video();
        orbitaEp1.setTitulo("Episódio 1");
        orbitaEp1.setTemporada(1);
        orbitaEp1.setNumero(1);
        orbitaEp1.setUrlYoutube("https://www.youtube.com/watch?v=mN0zPOpADL4");
        orbitaEp1.setFimAberturaSegundos(20);
        orbitaEp1.setConteudo(orbita);
        videoRepository.save(orbitaEp1);

        // Série: Órbita · Episódio 2
        Video orbitaEp2 = new Video();
        orbitaEp2.setTitulo("Episódio 2");
        orbitaEp2.setTemporada(1);
        orbitaEp2.setNumero(2);
        orbitaEp2.setUrlYoutube("https://www.youtube.com/watch?v=PVGeM40dABA");
        orbitaEp2.setFimAberturaSegundos(20);
        orbitaEp2.setConteudo(orbita);
        videoRepository.save(orbitaEp2);

        // Série: Órbita · Episódio 3
        Video orbitaEp3 = new Video();
        orbitaEp3.setTitulo("Episódio 3");
        orbitaEp3.setTemporada(1);
        orbitaEp3.setNumero(3);
        orbitaEp3.setUrlYoutube("https://www.youtube.com/watch?v=_cMxraX_5RE");
        orbitaEp3.setFimAberturaSegundos(20);
        orbitaEp3.setConteudo(orbita);
        videoRepository.save(orbitaEp3);

        // Série: Último Serviço
        Conteudo ultimoServico = new Conteudo();
        ultimoServico.setTitulo("Último Serviço");
        ultimoServico.setDescricao("Entre o calor da cozinha e a pressão de recomeçar, uma chef busca o ingrediente que falta em sua própria história.");
        ultimoServico.setTipo(TipoConteudo.SERIE);
        ultimoServico.setGenero("Drama");
        ultimoServico.setUrlCapa("imagens/scene-8.jpg");
        ultimoServico.setUrlBanner("imagens/scene-8.jpg");
        conteudoRepository.save(ultimoServico);

        // Série: Último Serviço · Episódio 1
        Video ultimoServicoEp1 = new Video();
        ultimoServicoEp1.setTitulo("Episódio 1");
        ultimoServicoEp1.setTemporada(1);
        ultimoServicoEp1.setNumero(1);
        ultimoServicoEp1.setUrlYoutube("https://www.youtube.com/watch?v=UXqq0ZvbOnk");
        ultimoServicoEp1.setFimAberturaSegundos(20);
        ultimoServicoEp1.setConteudo(ultimoServico);
        videoRepository.save(ultimoServicoEp1);

        // Série: Último Serviço · Episódio 2
        Video ultimoServicoEp2 = new Video();
        ultimoServicoEp2.setTitulo("Episódio 2");
        ultimoServicoEp2.setTemporada(1);
        ultimoServicoEp2.setNumero(2);
        ultimoServicoEp2.setUrlYoutube("https://www.youtube.com/watch?v=aqz-KE-bpKQ");
        ultimoServicoEp2.setFimAberturaSegundos(20);
        ultimoServicoEp2.setConteudo(ultimoServico);
        videoRepository.save(ultimoServicoEp2);

        // Série: Último Serviço · Episódio 3
        Video ultimoServicoEp3 = new Video();
        ultimoServicoEp3.setTitulo("Episódio 3");
        ultimoServicoEp3.setTemporada(1);
        ultimoServicoEp3.setNumero(3);
        ultimoServicoEp3.setUrlYoutube("https://www.youtube.com/watch?v=eRsGyueVLvQ");
        ultimoServicoEp3.setFimAberturaSegundos(20);
        ultimoServicoEp3.setConteudo(ultimoServico);
        videoRepository.save(ultimoServicoEp3);
    }
}
