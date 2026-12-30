import java.util.Scanner;

public class Operadores8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b, c, x1, x2;

        System.out.println("Digita la variable a: ");
        a = sc.nextDouble();
        System.out.println("Digita la variable b: ");
        b = sc.nextDouble();
        System.out.println("Digita la variable c: ");
        c = sc.nextDouble();

        x1 = (-b + Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);
        x2 = (-b - Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);

        System.out.println("El resultado es: " + x1);
        System.out.println("El resultado es: " + x2);
    }
}
