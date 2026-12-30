import javax.swing.JOptionPane;

public class Condicionales7 {
    public static void main(String[] args) {
        int n1, n2, n3;

        n1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digita el primero número"));
        n2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digita el segundo número"));
        n3 = Integer.parseInt(JOptionPane.showInputDialog(null, "Digita el tercer número"));

        if ((n1 > n2) && (n2 > n3)) {
            JOptionPane.showMessageDialog(null, "Ordenados: " + n1 + " - " + n2 + " - " + n3);
        } else if ((n2 > n3) && (n3 > n1)) {
            JOptionPane.showMessageDialog(null, "Ordenados: " + n2 + " - " + n3 + " - " + n1);
        } else if ((n3 > n1) && (n1 > n2)) {
            JOptionPane.showMessageDialog(null, "Ordenados: " + n3 + " - " + n1 + " - " + n2);
        } else if ((n3 > n2) && (n2 > n1)) {
            JOptionPane.showMessageDialog(null, "Ordenados: " + n3 + " - " + n2 + " - " + n1);
        }
        // 1, 4, 7
    }
}