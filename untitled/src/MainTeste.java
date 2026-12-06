import Persons.Aluno;
import Persons.Curso;
import Persons.Professor;

public class MainTeste {
     public static void main(String[] args) {

            Curso curso = new Curso("Engenharia de Software", "ES01", 3200);
            Professor prof = new Professor("Ana Silva", "POO", "REG-123");
            Aluno aluno1 = new Aluno("Carlos Souza", "2026001", curso);

            Turma turma = new Turma("T01-2026", prof, curso);
            turma.adicionarAluno(aluno1);

            System.out.println("Turma criada com sucesso: " + turma.getCodigo());
        }
    }
