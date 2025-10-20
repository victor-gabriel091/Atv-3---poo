package Questao06;

public class Principal {
    public static void main(String[] args) {
        Professor prof1 = new Professor("Marcos Silva");
        Turma turma1 = new Turma("TURMA-B");
        turma1.setProfessor(prof1);

        System.out.println("Resumo inicial da turma:");
        turma1.resumo();

        Professor prof2 = new Professor("Samara Souza");
        turma1.setProfessor(prof2);

        System.out.println("Resumo após troca de professor:");
        turma1.resumo();
    }
}
