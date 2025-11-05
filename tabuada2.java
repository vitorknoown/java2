import java.util.Scanner;

public class tabuada2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cont = 0;

        System.out.println("Digite um numero");
        int numero = scanner.nextInt();
        for (int i = 0; i<=10; i++){
            int resultado = numero + cont;
            System.out.println(numero +"*"+ cont +"="+ resultado);
            cont++;
        }

    }
}
