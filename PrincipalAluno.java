package exerciciopoo;

public class PrincipalAluno {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Jubileu", 2, 3, 4);
        Aluno aluno2 = new Aluno("Maria", 9, 8, 10);

        System.out.println(aluno.getNome());
        System.out.println("Nota 1: " + aluno.getNota1());
        System.out.println("Nota 2: " + aluno.getNota2());
        System.out.println("Nota 3: " + aluno.getNota3());
        System.out.println(aluno.calcularMedia());

        System.out.println(aluno2.getNome());
        System.out.println("Nota 1: " + aluno2.getNota1());
        System.out.println("Nota 2: " + aluno2.getNota2());
        System.out.println("Nota 3: " + aluno2.getNota3());
        System.out.println(aluno2.calcularMedia());
    }
    
}
