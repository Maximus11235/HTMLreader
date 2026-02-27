import javax.swing.text.html.parser.Element;

import org.jsoup.*;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
public class Leitor {
    public void Ler(String str){
        try{
            Document documento= Jsoup.connect(str).get();
            // System.out.println(documento);
            Elements links= documento.select("a");
            
            for(org.jsoup.nodes.Element link:links){
                String texto= link.text();
                String url= link.absUrl("href");
                
                if(!url.isEmpty()&&!url.equals("#")&&texto.contains("Capítulo")&&!texto.contains("Elite")){
                    System.out.println("Texto: "+ texto);                
                    System.out.println("link: "+url);
                    System.out.println("===========================");
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}