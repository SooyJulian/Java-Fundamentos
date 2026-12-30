import javax.swing.JOptionPane;

public class Condiciones13 {
    public static void main(String[] args) {
        int op;
        double d = 1000, retirar, ingresar;

        op = Integer.parseInt(JOptionPane
                .showInputDialog("Cajero Automatico\n" + "1.Ingresar Dinero\n" + "2.Retirar Dinero\n" + "3.Salir"));

        switch (op) {
            case 1:
                ingresar = Double.parseDouble(
                        JOptionPane.showInputDialog("Saldo Actual:\n" + d + "\nDigita cuanto quieres ingresar"));
                d += ingresar;
                JOptionPane.showMessageDialog(null, "Ingresaste:" + ingresar + "\nEn tu cuenta actualmente hay:" + d);
                break;
            case 2:
                retirar = Double.parseDouble(
                        JOptionPane.showInputDialog("Saldo Actual:\n" + d + "\nDigita cuanto quieres retirar"));
                if (retirar <= 1000) {
                    d -= retirar;
                    JOptionPane.showMessageDialog(null, "Retiraste:" + retirar + "\nEn tu cuenta quedan:" + d);
                } else {
                    JOptionPane.showMessageDialog(null, "No tienes suficientes fondos");
                }
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "HAS SALIDO DEL SISTEMA\n" + "GRACIAS");
                break;
            default:
                JOptionPane.showMessageDialog(null, "La opción es incorrecta");
                break;
        }
    }
}