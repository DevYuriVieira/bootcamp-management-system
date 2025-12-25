import dio.desafio.dominio.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("curso Java");
        curso1.setDescricao("descrição curso Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso JS");
        curso2.setDescricao("descrição curso JS");
        curso2.setCargaHoraria(4);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("descrição mentoria de Java");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamo Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devRambo = new Dev();
        devRambo.setNome("Rambo");
        devRambo.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos Rambo" + devRambo.getConteudosInscritos());
        devRambo.progredir();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos Rambo" + devRambo.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos Rambo" + devRambo.getConteudosConcluidos());
        System.out.println("XP:" + devRambo.calcularXp());
        System.out.println("O João finalizou o bootcamp? " + devRambo.finalizouBootcamp(bootcamp));

        System.out.println("---");

        Dev devRocky = new Dev();
        devRocky.setNome("Rocky Balboa");
        devRocky.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos Inscritos Rocky" + devRocky.getConteudosInscritos());
        devRocky.progredir();
        devRocky.progredir();
        devRocky.progredir();
        System.out.println("-");
        System.out.println("Conteúdos Inscritos Rocky" + devRocky.getConteudosInscritos());
        System.out.println("Conteúdos Concluídos Rocky" + devRocky.getConteudosConcluidos());
        System.out.println("XP:" + devRocky.calcularXp());
        System.out.println("O João finalizou o bootcamp? " + devRocky.finalizouBootcamp(bootcamp));

        System.out.println("------- RANKING DE XP -------");
        Set<Dev> ranking = new LinkedHashSet<>();
        ranking.add(devRambo);
        ranking.add(devRocky);

        ranking.stream()
                .sorted((dev1, dev2) -> Double.compare(dev2.calcularXp(), dev1.calcularXp()))
                .forEach(dev -> System.out.println(dev.getNome() + " - XP: " + dev.calcularXp()));
    }
}
