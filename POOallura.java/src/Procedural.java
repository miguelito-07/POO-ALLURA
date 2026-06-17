
import java.util.Scanner;

public class Procedural {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o nome do usuário");
    String nome = scanner.nextLine();
    
    System.out.println("Digite o CPF: ");
    String CPF = scanner.nextLine();    

    System.out.println("Digite o e-mail");
    String email = scanner.nextLine();

    System.out.println("Digite a senha: ");
    String senha = scanner.nextLine();

    System.out.println(nome);
    System.out.println(CPF);
    System.out.println(email);
    System.out.println(senha);

    scanner.close();

    }
}
