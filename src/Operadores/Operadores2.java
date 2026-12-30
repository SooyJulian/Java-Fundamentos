import java.util.Scanner;

public class Operadores2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sal1, sem1, salariototal;

        System.out.println("Digite el salario del empleado por hora: ");
        sal1 = sc.nextDouble();

        System.out.println("Digite cuantas horas trabajo el empleado en la semana: ");
        sem1 = sc.nextDouble();

        salariototal = sal1 * sem1;
        System.out.println("/nEl salario del trabajador es:" + salariototal);
    }
}