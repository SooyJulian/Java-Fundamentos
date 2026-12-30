import java.util.Scanner;
import javax.swing.JOptionPane;

public class Condicionales1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número entero: "));

        if (num % 10 == 0)
            JOptionPane.showMessageDialog(null, "El número es múltiplo de 10");
        else
            JOptionPane.showMessageDialog(null, "El número no es múltiplo de 10");
    }
}