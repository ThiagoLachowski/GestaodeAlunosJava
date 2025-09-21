
package com.mycompany.TDE01;  
// Define o pacote em que a classe está localizada. 
// Pacotes ajudam na organização lógica das classes dentro do projeto.

import java.util.ArrayList; 
import java.util.List; 
// Importa as bibliotecas necessárias para manipulação de listas. 
// "List" é uma interface e "ArrayList" é uma implementação dessa interface. 

public class Turma {  
    // Classe que representa uma Turma, composta por um nome e uma lista de alunos.

    private String nomeTurma;  
    // Atributo que armazena o nome da turma.

    private List<Aluno> alunos;  
    // Atributo que armazena os alunos da turma.
    // Usa a interface "List" para maior flexibilidade e a implementação "ArrayList".

    public Turma(String nomeTurma) {  
        // Construtor da classe.
        // Recebe o nome da turma como parâmetro e inicializa a lista de alunos.
        this.nomeTurma = nomeTurma;  
        this.alunos = new ArrayList<>();  
    }

    public void adicionarAluno(Aluno aluno) {  
        // Método para adicionar um aluno à turma.
        alunos.add(aluno);  
    }  

    public void removerAluno(String matricula) {  
        // Método para remover um aluno da turma com base em sua matrícula.
        // O método "removeIf" percorre a lista e remove qualquer aluno 
        // cuja matrícula seja igual à informada.
        alunos.removeIf(aluno -> aluno.getMatricula().equals(matricula));  
    }  

    public double calcularMediaTurma() {  
        // Método que calcula a média das notas da turma.
        // Primeiro verifica se a lista está vazia para evitar divisão por zero.
        if (alunos.isEmpty()) return 0;  
        
        double soma = 0;  
        for (Aluno aluno : alunos) {  
            soma += aluno.getNota();  // Soma as notas de todos os alunos
        }  
        return soma / alunos.size();  // Divide pela quantidade de alunos para obter a média
    }  

    public void listarAlunos() {  
        // Método que lista todos os alunos da turma.
        // Percorre a lista e imprime as informações de cada aluno.
        for (Aluno aluno : alunos) {  
            System.out.println(aluno.getInfo());  
        }  
    }  
}
