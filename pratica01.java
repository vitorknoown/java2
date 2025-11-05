import java.util.Scanner;

public class pratica01 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero para a contagem regressiva: ");
        int numero = scanner.nextInt();

        while(numero >= 0) {
            System.out.println(numero);
            numero--;
        }
    }
}
