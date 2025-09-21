
package com.mycompany.TDE01; 
// Define o pacote em que a classe está localizada. Pacotes organizam as classes em grupos lógicos.

public abstract class Pessoa {  
    // Classe abstrata que representa o conceito genérico de uma pessoa.
    // Sendo abstrata, não pode ser instanciada diretamente. 
    // Serve como modelo para outras classes que herdarão suas características.

    private String nome;  
    private int idade;   
    // Atributos privados que representam o estado interno da classe.
    // O modificador "private" garante o encapsulamento, impedindo o acesso direto
    // a esses atributos por outras classes. O acesso será feito por métodos públicos (getters e setters).

    public Pessoa(String nome, int idade) {  
        // Construtor da classe Pessoa.
        // É utilizado para inicializar os atributos "nome" e "idade" 
        // no momento em que uma subclasse for instanciada.
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() { 
        // Método getter para o atributo "nome".
        // Retorna o valor atual do atributo, permitindo acesso controlado a ele.
        return nome; 
    }  

    public void setNome(String nome) {  
        // Método setter para o atributo "nome".
        // Permite alterar o valor do atributo de forma controlada.
        this.nome = nome; 
    }  

    public int getIdade() {  
        // Método getter para o atributo "idade".
        // Retorna o valor atual do atributo.
        return idade; 
    }  

    public void setIdade(int idade) {  
        // Método setter para o atributo "idade".
        // Permite alterar o valor do atributo de forma controlada.
        this.idade = idade; 
    }  

    public abstract String getInfo();  
    // Método abstrato que obriga todas as subclasses a fornecerem uma implementação própria.
    // Esse método deverá retornar informações específicas sobre a classe filha.
}
