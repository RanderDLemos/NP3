import br.inatel.animais.Animal;
import br.inatel.animais.Cachorro;
import br.inatel.animais.Gato;
import br.inatel.animais.Passaro;

import java.util.List;

public class Main {
    public static void main(String[] args){
        Animal gato = new Gato("Ambrosio", 2020);
        Animal cao = new Cachorro("Adamastor", 2018);
        Animal passaro = new Passaro("Mirtilo", 2010);

        Veterinario veterinario = new Veterinario("Tadeu");

        List<Consulta> consulta = new Consulta[];

        Clinica srs = new Clinica("Santa Roots", consulta);
        srs.mostrarConsultas(consulta);

        System.out.println("Emitindo sons: ");
        gato.emitirSom();
        cao.emitirSom();
        passaro.emitirSom();
        System.out.println("--------------------------------------------");

        System.out.println("Alimentando: ");
        gato.alimentar();
        cao.alimentar();
        passaro.alimentar();
        System.out.println("--------------------------------------------");

        System.out.println("Examinando animais: ");
        veterinario.examinar(gato);
        veterinario.examinar(cao);
        veterinario.examinar(passaro);
        System.out.println("---------------------------------------------");






    }
}
