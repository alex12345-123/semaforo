package es.etg.dam;

public class Main {
    public static void main(String[] args) {

    Exposicion exposicion = new Exposicion();
    Thread alfarero = new Thread (new Alfarero (exposicion));
    Thread vendedor = new Thread(new Vendedor(exposicion));

    alfarero.start();
    vendedor.start();
    
    }
}