package com.ac1.parte_2;

import com.ac1.parte_2.model.Diretor;
import com.ac1.parte_2.model.Filme;
import com.ac1.parte_2.repository.DiretorRepository;
import com.ac1.parte_2.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Parte2Application implements CommandLineRunner {

    @Autowired
    private FilmeRepository filmeRepository;

    @Autowired
    private DiretorRepository diretorRepository;

    public static void main(String[] args) {
        SpringApplication.run(Parte2Application.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("====== INICIANDO ======\n");

        System.out.println("===== TESTANDO FILMES SEM DIRETOR =====");

        Filme filme1 = Filme.builder()
                .titulo("Parasita")
                .duracao(132)
                .build();

        Filme filme2 = Filme.builder()
                .titulo("Fragmentado")
                .duracao(117)
                .build();

        Filme filme3 = Filme.builder()
                .titulo("Corra!")
                .duracao(104)
                .build();

        filmeRepository.saveAll(Arrays.asList(filme1, filme2, filme3));
        System.out.println(" 3 filmes inseridos com sucesso!\n");


        System.out.println(" FILMES COM DURAÇÃO MAIOR QUE 130 MINUTOS:");
        List<Filme> filmesLongos = filmeRepository.findByDuracaoGreaterThan(130);
        filmesLongos.forEach(f -> System.out.println("- " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        System.out.println();


        System.out.println(" FILMES COM DURAÇÃO MENOR OU IGUAL A 120 MINUTOS:");
        List<Filme> filmesCurtos = filmeRepository.findByDuracaoLessThanEqual(120);
        filmesCurtos.forEach(f -> System.out.println("- " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
        System.out.println();


        System.out.println(" FILMES QUE COMEÇAM COM 'C':");
        List<Filme> filmesComC = filmeRepository.findByTituloStartingWithIgnoreCase("C");
        filmesComC.forEach(f -> System.out.println("- " + f.getTitulo()));
        System.out.println();


        System.out.println("===== TESTANDO DIRETORES COM FILMES =====");

        Diretor diretor1 = Diretor.builder()
                .nome("David Fincher")
                .build();

        Diretor diretor2 = Diretor.builder()
                .nome("Christopher Nolan")
                .build();

        diretor1 = diretorRepository.save(diretor1);
        diretor2 = diretorRepository.save(diretor2);

        Filme filmeComDiretor1 = Filme.builder()
                .titulo("A Rede Social")
                .duracao(120)
                .diretor(diretor1)
                .build();

        Filme filmeComDiretor2 = Filme.builder()
                .titulo("O Cavaleiro das Trevas")
                .duracao(152)
                .diretor(diretor2)
                .build();

        Filme filmeComDiretor3 = Filme.builder()
                .titulo("A Origem")
                .duracao(148)
                .diretor(diretor2)
                .build();

        filmeRepository.saveAll(Arrays.asList(filmeComDiretor1, filmeComDiretor2, filmeComDiretor3));
        System.out.println(" 2 diretores com filmes associados inseridos!\n");

        System.out.println(" DIRETORES CUJO NOME COMEÇA COM 'David':");
        List<Diretor> diretoresDavid = diretorRepository.findByNomeStartingWith("David");
        diretoresDavid.forEach(d -> System.out.println("- " + d.getNome()));
        System.out.println();

        System.out.println(" DIRETOR COM ID " + diretor2.getId() + " E SEUS FILMES (usando LEFT JOIN FETCH):");
        Optional<Diretor> diretorComFilmes = diretorRepository.findByIdWithFilmes(diretor2.getId());
        if (diretorComFilmes.isPresent()) {
            Diretor d = diretorComFilmes.get();
            System.out.println("Diretor: " + d.getNome());
            System.out.println("Filmes dirigidos:");
            if (d.getFilmes() != null && !d.getFilmes().isEmpty()) {
                d.getFilmes().forEach(f -> System.out.println("  - " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
            } else {
                System.out.println("  - (Nenhum filme encontrado nesta consulta)");
            }
        }
        System.out.println();

        System.out.println(" DIRETOR COM ID " + diretor1.getId() + " E SEUS FILMES ");
        Optional<Diretor> diretor1ComFilmes = diretorRepository.findByIdWithFilmes(diretor1.getId());
        if (diretor1ComFilmes.isPresent()) {
            Diretor d = diretor1ComFilmes.get();
            System.out.println("Diretor: " + d.getNome());
            System.out.println("Filmes dirigidos:");
            if (d.getFilmes() != null && !d.getFilmes().isEmpty()) {
                d.getFilmes().forEach(f -> System.out.println("  - " + f.getTitulo() + " (" + f.getDuracao() + " min)"));
            } else {
                System.out.println("  - (Nenhum filme encontrado nesta consulta)");
            }
        }

    }
}


