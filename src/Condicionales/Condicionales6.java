import java.util.Scanner;

import javax.swing.JOptionPane;

public class Condicionales6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2;

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digita el primer nùmero"));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digita el segundo nùmero"));

        if (n1 % 2 == 0 && n2 % 2 == 0) {
            JOptionPane.showInternalMessageDialog(null, "Los dos nùmeros son pares");
        } else if (n1 % 2 == 1 && n2 % 2 == 1) {
            JOptionPane.showMessageDialog(null, "Los 2 nùmeros son impares");
        }
    }
}