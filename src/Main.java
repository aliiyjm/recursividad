import java.util.Scanner;

public class Main {
    static int suma(int n) {
        if (n == 1) {
            System.out.println("1");
            return 1;
        } else {
            int suma = suma(n - 1);
            System.out.println(" + " + n);
            return suma + n;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un numero: ");
        int n = sc.nextInt();

        int resultado = suma(n);
        System.out.println(" = " + resultado);
    }
}