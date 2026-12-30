import java.util.Scanner;

public class Operadoes3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x, dl, dj, sum;
        System.out.println("Digita cuantos dolares tiene Guillermo:");
        x = sc.nextDouble();
        dl = x / 2;
        dj = (x + dl) / 2;

        sum = x + dl + dj;

        System.out.print("La cantidad de dolares que tienen entre los 3 es: " + sum);
    }
}