package Questao06;

public class Turma {
    private String codigo;
    private Professor professor; 

    public Turma(String codigo) {
        this.codigo = codigo;
    }

    public void setProfessor(Professor p) {
        this.professor = p;
    }

    public void resumo() {
        if (professor != null) {
            System.out.println("Código da turma: " + codigo);
            System.out.println("Professor: " + professor.getNome());
        } else {
            System.out.println("Código da turma: " + codigo);
            System.out.println("Professor: não definido.");
        }
        System.out.println("------------------------------------");
    }
}
