
package com.mycompany.TDE01;

import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private Turma turma;
    
    public Menu() {
        scanner = new Scanner(System.in);
        turma = new Turma("Turma A");
    }
    
    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE GERENCIAMENTO ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Listar Alunos");
            System.out.println("3. Calcular Media da Turma");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1 -> cadastrarAluno();
                case 2 -> turma.listarAlunos();
                case 3 -> System.out.println("Media da turma: " + turma.calcularMediaTurma());
                case 4 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }
        } while (opcao != 4);
    }
    
    private void cadastrarAluno() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Matricula: ");
        String matricula = scanner.nextLine();
        System.out.print("Nota: ");
        double nota = scanner.nextDouble();
        
        Aluno aluno = new Aluno(nome, idade, matricula, nota);
        turma.adicionarAluno(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }
}