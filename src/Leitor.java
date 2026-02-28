import java.net.URL;

import javax.swing.JCheckBox;
import javax.swing.text.html.parser.Element;
import org.jsoup.*;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

public class Leitor {
    //======================Abre o link da página para ler os capitulos===========================
    public void BuscarCapitulos(String str){
        int i=0;
        try{
            Document documento= Jsoup.connect(str).get();
            // System.out.println(documento);
            Elements links= documento.select("a");
            
            for(org.jsoup.nodes.Element link:links){
                String texto= link.text();
                String url= link.absUrl("href");
                
                if(!url.isEmpty()&&!url.equals("#")&&texto.contains("Capítulo")&&!texto.contains("Elite")&&i!=1){
                    System.out.println("Texto: "+ texto);                
                    System.out.println("link: "+url);
                    System.out.println("===========================");
                    i++;
                    //this.CheckBox(texto, url);
                    System.out.printf(this.LerCapitulo(url));
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    /*LerCapitulo:
    - Será chamado somente quando o botão de converter do checkbox for pressionado
    - Retornará cada capitulo para o ConversorPDF, que juntará todos os capítulos em uma só string*/
    
    //=====================Lê o capitulo completamente até o final e guarda em um StringBuilder=====================
    public String LerCapitulo(String str){
        String textoGrande= new String(); 
        try{
            Document capitulo= Jsoup.connect(str).get();
            StringBuilder stringBuilder= new StringBuilder();
            
            Elements articles= capitulo.select("article");
            for(org.jsoup.nodes.Element article:articles){//só tem um article por link
                
                Elements paragrafos= article.select("p");
                
                for(org.jsoup.nodes.Element paragrafo:paragrafos){
                
                    String texto= paragrafo.text(); //a String vai ser passada para o stringbuilder com espaçamento correto
                    //System.out.println(texto);
                    stringBuilder.append(paragrafo.text()+"\n\n");
                }           
            }
            textoGrande= stringBuilder.toString();
        }catch(Exception e){
            e.printStackTrace();
        }
        return textoGrande;
    }
    
}