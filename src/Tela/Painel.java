package Tela;

import javax.swing.*;
import java.awt.*;

public class Painel extends JFrame{
    
    public void Painel(){
        //=========Tela===========
        this.setTitle("Luminaria");
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(800,500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }

}
/*CheckBox:
    - pegará o titulo e a string url do buscador de capitulos
    - construirá no painel os itens a serem exibidos para marcação
    - guardará todos os links em um array list e esperará o comando do botão para passar o array
    para o LerCapitulo */
    //=====================Marca os capitulos no check box em lista=================================================
    private void CheckBox(String texto, String url) {
        JCheckBox 
    }