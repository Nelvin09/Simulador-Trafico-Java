package trafico;
import javax.swing.SwingUtilities;
public final class Main {
    public static void main(String[] args){ SwingUtilities.invokeLater(()->new VentanaPrincipal().setVisible(true)); }
}
