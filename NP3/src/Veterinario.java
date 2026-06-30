import br.inatel.animais.Animal;

public class Veterinario {
    public String nome;

    public Veterinario(String nome) {
        this.nome = nome;
    }

    public void examinar(Animal animal){
        System.out.println(this.nome + " examinou " + animal.getNome() + " com sucesso.");
    }
}
