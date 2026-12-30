import java.util.Scanner;

public class Operadores5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double par, ex1, ex2, ex3, cf;

        System.out.println("Digita la calificacion del alumno en participaciòn: ");
        par = sc.nextDouble();
        System.out.println("Digita la calificacion del alumno en el primer examen: ");
        ex1 = sc.nextDouble();
        System.out.println("Digita la calificacion del alumno en el segundo examen: ");
        ex2 = sc.nextDouble();
        System.out.println("Digita la calificacion del alumno en el tercer examen: ");
        ex3 = sc.nextDouble();

        par *= 0.10;
        ex1 *= 0.25;
        ex2 *= 0.25;
        ex3 *= 0.40;

        cf = par + ex1 + ex2 + ex3;

        System.out.println("La calificacion final del alumno es: " + cf);
    }
}