import javax.swing.JOptionPane;

public class Condicionales8 {
    public static void main(String[] args) {
        int n;

        n = Integer.parseInt(JOptionPane.showInputDialog("Digita un nùmero entre 0 y 99999"));
        if (n >= 0 && n <= 99999) {
            if (n >= 0 && n <= 9) {
                JOptionPane.showMessageDialog(null, "El nùmero " + n + " Tiene una sola cifra");
            } else if (n >= 10 && n <= 99) {
                JOptionPane.showMessageDialog(null, "El nùmero " + n + " Tiene una dos cifras");
            } else if (n >= 100 && n <= 999) {
                JOptionPane.showMessageDialog(null, "El nùmero " + n + " Tiene una tres cifras");
            } else if (n >= 1000 && n <= 9999) {
                JOptionPane.showMessageDialog(null, "El nùmero " + n + " Tiene una cuatro cifras");
            } else if (n >= 10000 && n <= 99999) {
                JOptionPane.showMessageDialog(null, "El nùmero " + n + " Tiene una cinco cifras");
            }
        } else {
            JOptionPane.showInternalMessageDialog(null, "Esta fuera del rango");
        }
    }
}