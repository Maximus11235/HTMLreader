import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Tela.*;
public class App {
    public static void main(String[] args) {
        //Painel painel= new Painel();
        Leitor leitor= new Leitor();
        leitor.BuscarCapitulos(JOptionPane.showInputDialog("digite link do site:"));
    }
}