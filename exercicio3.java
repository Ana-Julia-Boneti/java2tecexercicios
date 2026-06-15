import java.util.Scanner;

public class exercicio3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual velocidade o carro está");
        double velocidade = scanner.nextDouble();

        if (velocidade <= 80) {
            System.out.println("Você é menor de idade");
        } else {
            System.out.println("Você é maior de idade, já pode ser preso");
        } 
       
    
        }
    }
