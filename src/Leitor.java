import java.net.URL;

import javax.swing.text.html.parser.Element;

import org.jsoup.*;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
public class Leitor {
    public void BuscarCapitulos(String str){
        int i=0;
        try{
            Document documento= Jsoup.connect(str).get();
            // System.out.println(documento);
            Elements links= documento.select("a");
            
            for(org.jsoup.nodes.Element link:links){
                String texto= link.text();
                String url= link.absUrl("href");
                
                if(!url.isEmpty()&&!url.equals("#")&&texto.contains("Capítulo")&&!texto.contains("Elite")&&i!=2){
                    System.out.println("Texto: "+ texto);                
                    System.out.println("link: "+url);
                    System.out.println("===========================");
                    i++;
                    this.LerCapitulo(url);
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void LerCapitulo(String s){
        try{
            Document capitulo= Jsoup.connect(s).get();
            
            Elements articles= capitulo.select("article");
            
            for(org.jsoup.nodes.Element article:articles){
                
                Elements paragrafos= article.select("p");
            
                for(org.jsoup.nodes.Element paragrafo:paragrafos){
                
                    String texto= paragrafo.text();
                
                    System.out.println(texto+"\n");           
                }           
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
}