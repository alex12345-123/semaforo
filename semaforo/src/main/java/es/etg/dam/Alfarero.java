package es.etg.dam;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Alfarero implements Runnable {


    private Exposicion exposicion;
   

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                exposicion.exponer(i);
                Thread.sleep(500);
            } catch (InterruptedException e) {
            }
        }
    }
}
