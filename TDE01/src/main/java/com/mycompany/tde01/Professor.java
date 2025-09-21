package com.mycompany.TDE01;  
// Define o pacote onde a classe Professor está localizada.

public class Professor extends Pessoa {  
    // A classe Professor herda de Pessoa.
    // Ela acrescenta o atributo "disciplina", que representa a área de ensino do professor.

    private String disciplina;  
    // Atributo que armazena a disciplina lecionada pelo professor.

    public Professor(String nome, int idade, String disciplina) {  
        // Construtor da classe Professor.
        // Inicializa os atributos herdados (nome e idade) e o atributo específico disciplina.
        super(nome, idade);  
        this.disciplina = disciplina;  
    }

    public String getDisciplina() {  
        // Retorna a disciplina lecionada pelo professor.
        return disciplina;  
    }

    public void setDisciplina(String disciplina) {  
        // Atualiza a disciplina lecionada pelo professor.
        this.disciplina = disciplina;  
    }

    @Override  
    // Sobrescreve o método abstrato definido na classe Pessoa.
    public String getInfo() {  
        // Retorna uma representação textual com informações do professor.
        return "Professor: " + getNome() + " | Idade: " + getIdade() + " | Disciplina: " + disciplina;  
    }
}
