import java.util.Scanner;

public class exercicio1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite sua idade");
        double idade = scanner.nextDouble();

        if (idade < 18) {
            System.out.println("Você é menor de idade");
        } else {
            System.out.println("Você é maior de idade, já pode ser preso");
        } 
       
    
        }
    }
