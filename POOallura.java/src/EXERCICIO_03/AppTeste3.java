package EXERCICIO_03;

public class AppTeste3 {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();

        aluno1.setNome("Andrea Silva");
        aluno1.setMatricula("12AB4");

        Aluno aluno2 = new Aluno();

        aluno2.setNome("Bruno Souza");
        aluno2.setMatricula("12BC3");

        Turma turma13 = new Turma("TF13", 3, 1);

        aluno1.setTurma(turma13);
        aluno2.setTurma(turma13);

        System.out.println("Sala do aluno 1: " + aluno1.getTurma().getSala());

    }
}
