import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        Curso curso1 = new Curso();
        curso1.setTitulo("curso java");
        curso1.setDescricao("completo java");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso C#");
        curso2.setDescricao("completo C#");
        curso2.setCargaHoraria(10);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria java");
        mentoria.setDescricao("descrição mentoria java");
        mentoria.setData(LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Bootcamp Java Developper");
        bootcamp.setDescricao("Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev dev = new Dev();
        dev.setNome("Leandro");
        dev.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos Leandro:" + dev.getConteudosInscritos());
        System.out.println("-----------------");
        dev.progredir();
        dev.progredir();
        dev.progredir();
        System.out.println("Conteudos Inscritos Leandro:" + dev.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Leandro:" + dev.getConteudosConcluidos());
        System.out.println("XP: "+ dev.calcularTotalXP());
        System.out.println("-------------------------------------------------------------------------");
        Dev dev2 = new Dev();
        dev2.setNome("João");
        dev2.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos Joao:" + dev2.getConteudosInscritos());
        System.out.println("---------------");
        dev2.progredir();
        System.out.println("Conteudos Inscritos Joao:" + dev2.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Joao:" + dev2.getConteudosConcluidos());
        System.out.println("XP: "+ dev2.calcularTotalXP());
    }
}
