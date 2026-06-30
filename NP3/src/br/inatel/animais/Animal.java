package br.inatel.animais;

public abstract class Animal {
    protected String nome;
    public int anoNascimento;

    public String getNome() {
        return nome;
    }

    public Animal(String nome, int anoNascimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    public void emitirSom(){
        System.out.println("...");
    }

    public void alimentar(){
        System.out.println(nome + " alimentado.");
    }
}
