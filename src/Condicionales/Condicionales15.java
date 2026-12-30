import java.util.Scanner;

import javax.swing.JOptionPane;

public class Condicionales15 {
    public static void main(String[] args) {
        double a, b, c;

        a = Double.parseDouble(JOptionPane.showInputDialog("Digita el primer lado del triangulo"));
        b = Double.parseDouble(JOptionPane.showInputDialog("Digita el segundo lado del triangulo"));
        c = Double.parseDouble(JOptionPane.showInputDialog("Digita el tercer lado del triangulo"));

        if (a <= 0 || b <= 0 || c <= 0) {
            JOptionPane.showMessageDialog(null, "Un dato es incorrecto");
        } else if (a == b && b == c) {
            JOptionPane.showMessageDialog(null, "Es un triangulo equilatero");
        } else if (a == b || b == c || a == c) {
            JOptionPane.showMessageDialog(null, "Es un triangulo isoceles  ");
        } else if (a != b && b != c && a != c) {
            JOptionPane.showMessageDialog(null, "Es un triangulo escaleno");
        }

    }
}