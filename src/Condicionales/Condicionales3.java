import java.util.Scanner;
import javax.swing.JOptionPane;

public class Condicionales3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;

        letra = JOptionPane.showInputDialog("Digita una letra").charAt(0);

        if (Character.isUpperCase(letra)) {
            JOptionPane.showInternalMessageDialog(null, "Es una letra mayuscula");
        } else {
            JOptionPane.showInternalMessageDialog(null, "Es una letra minuscula");
        }
    }
}