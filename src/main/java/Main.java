import javax.persistence.*;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("SISTEMA ORIENTADO A OBJETOS (ObjectDB)");
        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine();

        System.out.print("Digite dois telefones separados por vírgula (ex: 1111,2222): ");
        String telefonesInput = scanner.nextLine();
        List<String> telefones = Arrays.asList(telefonesInput.split(","));

        // Cria o arquivo do banco de dados na raiz do projeto
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("banco_atividade.odb");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        Pessoa p = new Pessoa(nome, telefones);
        em.persist(p);

        em.getTransaction().commit();

        em.close();
        emf.close();

        System.out.println("\nSucesso! Objeto salvo no banco de dados.");
    }
}