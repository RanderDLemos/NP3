package br.inatel.animais;

public class Gato extends Animal implements Domesticavel {

    public Gato(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + ": miau");
    }

    @Override
    public void alimentar() {
        super.alimentar();
    }

    @Override
    public void brincar() {
        System.out.println(nome + " brincando");
    }
}
