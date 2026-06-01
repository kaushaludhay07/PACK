public class veicolo{  // classe di veicolo .
    private String marcia;   //  sono i attribuiti che sono sempre privati.
    private int anno;
     public  veicolo (String marcia; int anno){  //costruttore con parametri.
         this.marcia = marcia ; 
         this.anno = anno;      //indicato attributo della classe.
     }
     public String getmarcia(){  //permette di leggere il valore.
         return marcia; // cioe prende il valore e poi rimanda cioe restituisce 
     }
     public static void setmarcia(){      // permette di modificare il valore.
         this.marcia = marcia;
     }
     public int getanno(){
         return anno;
         
     }
     public static void setanno(){   //void significa che la funzione non ti restituisce proprio nulla. 
         this anno = anno; //static un pezzo di codice appartiene alla Classe stessa
     }
     
     public String descrizione {  //“Stampa le informazioni della veicolo”
         return "marcia:" + marcia +",anno :" + anno{
            
         }
     }
     