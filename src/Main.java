import br.dio.desafio.dominio.Bootcamp;
import br.dio.desafio.dominio.Curso;
import br.dio.desafio.dominio.Dev;
import br.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();

        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição Curso Java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();

        curso2.setTitulo("Curso Javascript");
        curso2.setDescricao("Descrição Curso Javascript");
        curso2.setCargaHoraria(4);

        //System.out.println(curso1);
        //System.out.println(curso2);

        Mentoria mentoria = new Mentoria();

        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("Descrição mentoria java");
        mentoria.setData(LocalDate.now());

        // System.out.println(mentoria);

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developer");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devCamila = new Dev();
        devCamila.setNome("Camila");
        devCamila.inscreverBootcamp(bootcamp);
        System.out.println("Conteúdos inscritos ("+devCamila.getNome()+"): " + devCamila.getConteudosInscritos());
        devCamila.progredir();
        System.out.println("Conteúdos inscritos ("+devCamila.getNome()+"): " + devCamila.getConteudosInscritos());
        System.out.println("Conteúdos concluídos ("+devCamila.getNome()+"): " + devCamila.getConteudosConcluidos());
        System.out.println("XP ("+devCamila.getNome()+"): " + devCamila.calcularXP());

        Dev devArthur = new Dev();
        devArthur.setNome("Arthur");
        devArthur.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos ("+devArthur.getNome()+"): " + devArthur.getConteudosInscritos());
        devArthur.progredir();
        devArthur.progredir();
        System.out.println("Conteudos inscritos ("+devArthur.getNome()+"): " + devArthur.getConteudosInscritos());
        System.out.println("Conteudos concluídos ("+devArthur.getNome()+"): " + devArthur.getConteudosConcluidos());
        System.out.println("XP ("+devArthur.getNome()+"): " + devArthur.calcularXP());


    }
}