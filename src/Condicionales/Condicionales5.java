import java.util.Scanner;

import javax.swing.JOptionPane;

public class Condicionales5 {
    public static void main(String[] args) {
        int h, hn, st;

        h = Integer.parseInt(JOptionPane.showInputDialog("Digita cuantas horas trabajo el empleado"));

        if (h < 40) {
            h *= 16;
            JOptionPane.showMessageDialog(null, "Su salario es de: " + h);
        } else if (h > 40) {
            hn = h % 40;
            hn *= 20;
            h = 40 * 16;
            st = hn + h;
            JOptionPane.showMessageDialog(null, "El salario total es de: " + st);

        }
    }
}