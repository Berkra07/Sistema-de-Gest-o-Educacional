import Persons.Aluno;
import Persons.Curso;
import Persons.Professor;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos = new ArrayList<>();

    public Turma(String codigo,Professor professor, Curso curso ) {
        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException("Codigo da turma é obrigatorio");
        }

        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null) {
            this.listaAlunos.add(aluno);
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Aluno> getListaAlunos() {
        return listaAlunos;
    }

    public void setListaAlunos(List<Aluno> listaAlunos) {
        this.listaAlunos = listaAlunos;
    }
    
}
