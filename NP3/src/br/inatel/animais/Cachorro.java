package br.inatel.animais;

public class Cachorro extends Animal implements Domesticavel{
    public Cachorro(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + ": au au.");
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
