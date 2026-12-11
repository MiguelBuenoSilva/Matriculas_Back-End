package br.senac.sp.cursos.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "tb_matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "data_matricula", nullable = false)
    private LocalDate dataMatricula;

    @ManyToOne
    @JoinColumn(name = "id_alunos", nullable = false)
    private Aluno alunos;

    @ManyToOne
    @JoinColumn(name = "id_cursos", nullable = false)
    private Curso cursos;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public Aluno getAlunos() {
        return alunos;
    }

    public void setAlunos(Aluno alunos) {
        this.alunos = alunos;
    }

    public Curso getCursos() {
        return cursos;
    }

    public void setCursos(Curso cursos) {
        this.cursos = cursos;
    }
}
