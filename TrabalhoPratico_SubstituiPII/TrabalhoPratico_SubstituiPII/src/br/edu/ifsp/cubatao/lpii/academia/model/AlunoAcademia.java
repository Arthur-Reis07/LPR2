package br.edu.ifsp.cubatao.lpii.academia.model;

/**
 * Modelo de dados representando um Aluno de Academia.
 * IFSP - Campus Cubatão
 * Disciplina: LPII (Java) - CTI 471
 * Professor: Wellington Tuler Moraes
 * Trabalho Prático - Substitui PII
 * Aluno: Marcos Daniel Tartaglione dos Santos Andrade
 */
public class AlunoAcademia {

    private int id;
    private String nome;
    private int idade;
    private float peso;
    private float altura;
    private String objetivo;

    public AlunoAcademia() {
    }

    public AlunoAcademia(String nome, int idade, float peso, float altura, String objetivo) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }
}
