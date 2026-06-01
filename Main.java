

public class Main
{
	public static void main(String[] args) { //Questa è la funzione che Java esegue per prima quando avvii il programma.
	 // Creazione array di Auto
        Auto[] auto = new Auto[3];

        // Inizializzazione
        auto[0] = new Auto("Fiat", 2010, 5);
        auto[1] = new Auto("BMW", 2018, 3);
        auto[2] = new Auto("Toyota", 2022, 5);

        // Creazione array di Moto
        Moto[] moto = new Moto[3];

        // Inizializzazione
        moto[0] = new Moto("Yamaha", 2015, 600);
        moto[1] = new Moto("Honda", 2020, 750);
        moto[2] = new Moto("Ducati", 2023, 1100);

        // Stampa Auto
        System.out.println("=== AUTO ===");
        for (int i = 0; i < auto.length; i++) { //parti da 0 finche non arrivi a 3 aumenta di 1 
            System.out.println(auto[i].descrizione()); //stampa ogni auto con la descrizione 
        }

        // Stampa Moto
        System.out.println("\n=== MOTO ===");
        for (int i = 0; i < moto.length; i++) {
            System.out.println(moto[i].descrizione()); //stampa ogni moto con la descrizione 
        }
    }
	}
