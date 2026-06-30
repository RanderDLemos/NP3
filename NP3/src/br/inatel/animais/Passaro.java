package br.inatel.animais;

public class Passaro extends Animal{
    public Passaro(String nome, int anoNascimento) {
        super(nome, anoNascimento);
    }

    @Override
    public void alimentar() {
        super.alimentar();
    }

    @Override
    public void emitirSom() {
        System.out.println(nome + ": flap flap (asas batendo kkk)");
    }
}
