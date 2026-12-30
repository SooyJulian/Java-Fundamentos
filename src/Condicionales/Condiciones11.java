import javax.swing.JOptionPane;

public class Condiciones11 {
    public static void main(String[] args) {
        double n1, n2, res;
        char op;
        op = Character.toLowerCase(JOptionPane
                .showInputDialog("Digita una opciòn\n" + "s.Suma\n" + "r.RESTA\n" + "p.PRODUCTO\n" + "d.DIVISIÒN")
                .charAt(0));

        n1 = Double.parseDouble(JOptionPane.showInputDialog("Digita el primer nùmero"));
        n2 = Double.parseDouble(JOptionPane.showInputDialog("Digita eñ segundo nùmero"));

        switch (op) {
            case 's':
                res = n1 + n2;
                JOptionPane.showMessageDialog(null, "La suma es:" + res);
                break;
            case 'r':
                res = n1 - n2;
                JOptionPane.showMessageDialog(null, "La resta es:" + res);
                break;
            case 'p':
                res = n1 % n2;
                JOptionPane.showMessageDialog(null, "El producto es:" + res);
                break;
            case 'd':
                res = n1 / n2;
                JOptionPane.showMessageDialog(null, "La division es:" + res);
                break;

            default:
                break;
        }
    }
}