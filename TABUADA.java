import java.util.Scanner;

public class TABUADA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int cont = 0;

        System.out.println("Digite um numero");
        int num = scanner.nextInt();
        for(int i = 1; i <= num; i++) {
            int result = num * cont;
            System.out.println(num +"*"+ cont +"="+ result);
            cont++;
        }
    }
}
