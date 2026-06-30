import java.util.List;

public class Clinica {
    private List<Consulta> consulta;
    public String nome;

    public Clinica(String nome, List<Consulta> consulta) {
        this.nome = nome;
        this.consulta = consulta;
    }

    public void mostrarConsultas(List consultas){
        for(Consulta c: consulta){

        }
    }
}
