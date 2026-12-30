import java.util.Scanner;
import javax.swing.JOptionPane;

public class Condicionales2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num1, num2;
        num1 = Integer.parseInt(JOptionPane.showInputDialog("Digita el primer número:"));
        num2 = Integer.parseInt(JOptionPane.showInputDialog("Digita el segundo número:"));

        if (num1 > num2)
            JOptionPane.showMessageDialog(null, "El primer número es mayor que el segundo");
        if (num1 < num2)
            JOptionPane.showMessageDialog(null, "El segundo número es mayor que el primero");
        else
            JOptionPane.showMessageDialog(null, "Los números son iguales");
        sc.close();
    }
}
