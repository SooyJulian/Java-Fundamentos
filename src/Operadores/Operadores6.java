import java.util.Scanner;

public class Operadores6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b, x = 2, res;

        System.out.println("Digita la variable a: ");
        a = sc.nextDouble();
        System.out.println("Digita la variable b: ");
        b = sc.nextDouble();

        res = Math.pow(a, x) + Math.pow(b, x) + 2 * (a * b);

        System.out.println("El resultado de la ecuacion es: " + res);
    }
}