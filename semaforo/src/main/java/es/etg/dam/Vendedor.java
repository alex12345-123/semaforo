package es.etg.dam;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class Vendedor implements Runnable {
    private static final int NUMERO = 500;

    private Exposicion exposicion;
 

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                exposicion.vender(i);
                Thread.sleep(NUMERO);
            } catch (InterruptedException e) {
            }
        }
    }
}
