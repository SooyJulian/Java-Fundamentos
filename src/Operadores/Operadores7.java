import java.util.Scanner;

public class Operadores7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h, hs, hd, hn;
        System.out.println("Digita el nùmero de horas: ");
        h = sc.nextInt();

        hs = h / 168;
        hd = (h % 168) / 24;
        hn = (h % 24);

        System.out.println("Al final son:  " + hs + " semanas, " + hd + " dias y " + hn + " horas");
    }
}