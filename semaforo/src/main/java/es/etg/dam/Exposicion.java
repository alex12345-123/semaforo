package es.etg.dam;

import java.util.concurrent.Semaphore;

public class Exposicion {

    private final int MAX_OBRAS = 1;
    private final int MIN_OBRAS = 0;
    private static final int NUM_HILO = 1;


    private int numObras = 0;


    private final Semaphore semaforo = new Semaphore(NUM_HILO);

    public void exponer(int numObra) throws InterruptedException {
        semaforo.acquire();
        try {
            if (numObras < MAX_OBRAS) {
            numObras++;
            System.out.println("Ha sido expuesto " + numObra);
            }
            
        } finally {
            semaforo.release();
        }
    }

    public void vender(int numObra) throws InterruptedException {
        semaforo.acquire();
        try {
            if (numObras > MIN_OBRAS) {
            numObras--;
            System.out.println("Vendido " + numObra);
            }
        } finally {
            semaforo.release();
        }
    }

}
