import javax.persistence.*;
import java.util.List;

@Entity
public class Pessoa {
    @Id @GeneratedValue
    private Long id;
    private String nome;
    private List<String> telefones;

    public Pessoa(String nome, List<String> telefones) {
        this.nome = nome;
        this.telefones = telefones;
    }
}