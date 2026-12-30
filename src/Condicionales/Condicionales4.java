import java.util.Scanner;
import javax.swing.JOptionPane;

public class Condicionales4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double compra, t;

        compra = Double.parseDouble(JOptionPane.showInputDialog("Digita cuanto compro el cliente"));

        if (compra > 300) {
            compra *= .80;
            JOptionPane.showMessageDialog(null, "Por el descuento del 20% el cliente al final pagara: " + compra);
        } else {
            JOptionPane.showMessageDialog(null, "El cliente no recibe ningun descuento y pagara: " + compra);
        }

    }
}