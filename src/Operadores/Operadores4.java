import java.util.Scanner;

public class Operadores4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sm = 1000, com = 150, x, vc, st;

        System.out.println("Digita la cantidad de carros vendidos por el empleado: ");
        x = sc.nextDouble();
        com = com * x;

        System.out.println("Digite el valor de cada carro vendido: ");
        vc = sc.nextDouble();
        vc *= 0.05;

        st = sm + com + vc;

        System.out.println("El salario total del vendedor es de: " + st);

    }
}