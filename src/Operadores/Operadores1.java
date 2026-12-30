import java.util.Scanner;

public class Operadores1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cal1, cal2, cal3, res;
        System.out.println("Digite la primera calificacion: ");
        cal1 = sc.nextDouble();
        System.out.println("Digite la segunda calificacion: ");
        cal2 = sc.nextDouble();
        System.out.println("Digite la tercera calificacion: ");
        cal3 = sc.nextDouble();

        res = (cal1 + cal2 + cal3) / 3;
        System.out.println("El promedio es: " + res);
    }
}
