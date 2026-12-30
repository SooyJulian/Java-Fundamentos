import java.util.Scanner;

import javax.swing.JOptionPane;

public class Condiciones12 {
    public static void main(String[] args) {
        float n;
        do {
            n = Float.parseFloat(JOptionPane.showInputDialog("Digita la nota del alumno:"));
            if (n < 0 || n > 10) {
                JOptionPane.showMessageDialog(null, "La nota es incorrecta");

            }
        } while (n < 0 || n > 10);

        if (n >= 0 || n <= 2) {
            JOptionPane.showMessageDialog(null, "Insuficiente");
        } else if (n >= 3 || n <= 4) {
            JOptionPane.showMessageDialog(null, "Suficiente");
        } else if (n >= 5 || n <= 6) {
            JOptionPane.showMessageDialog(null, "Bien");
        } else if (n >= 7 || n <= 8) {
            JOptionPane.showMessageDialog(null, "Notable");
        } else if (n >= 9 || n <= 10) {
            JOptionPane.showMessageDialog(null, "Sobresaliente");
        }

    }
}
