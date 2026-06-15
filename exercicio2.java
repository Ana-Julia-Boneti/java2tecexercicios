import java.util.Scanner;

public class exercicio2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a senha");
        double senha = scanner.nextDouble();

        if (senha == 12345) {
            System.out.println("A senha está correta");
        } else{
             System.out.println("A senha está errada");
        }
         scanner.close();
    }
}