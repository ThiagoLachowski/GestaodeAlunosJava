
package com.mycompany.TDE01;  
// Define o pacote onde a classe Aluno está localizada.
// Isso organiza melhor o projeto e facilita a manutenção.

public class Aluno extends Pessoa {  
    // A classe "Aluno" é uma subclasse de "Pessoa".
    // Ela herda os atributos e métodos da classe "Pessoa" (nome e idade),
    // e acrescenta características específicas de um aluno: matrícula e nota.

    private String matricula;  
    // Atributo que identifica unicamente cada aluno.

    private double nota;  
    // Atributo que armazena a nota do aluno.

    public Aluno(String nome, int idade, String matricula, double nota) {  
        // Construtor da classe "Aluno".
        // Recebe como parâmetros: nome, idade, matrícula e nota.
        // "super(nome, idade)" invoca o construtor da classe mãe (Pessoa),
        // garantindo que esses atributos também sejam inicializados corretamente.
        super(nome, idade);  
        this.matricula = matricula;  
        this.nota = nota;  
    }

    public String getMatricula() {  
        // Método getter para acessar a matrícula do aluno.
        return matricula;  
    }

    public void setMatricula(String matricula) {  
        // Método setter para modificar a matrícula do aluno.
        this.matricula = matricula;  
    }

    public double getNota() {  
        // Método getter para acessar a nota do aluno.
        return nota;  
    }

    public void setNota(double nota) {  
        // Método setter para modificar a nota do aluno.
        this.nota = nota;  
    }

    @Override  
    // A anotação "@Override" indica que este método está sobrescrevendo 
    // a versão abstrata definida na classe "Pessoa".
    public String getInfo() {  
        // Retorna uma string com informações detalhadas do aluno,
        // combinando valores herdados da classe "Pessoa" (nome)
        // com atributos específicos da classe "Aluno" (matrícula e nota).
        return "Aluno: " + getNome() + " | Matrícula: " + matricula + " | Nota: " + nota;  
    }
}
