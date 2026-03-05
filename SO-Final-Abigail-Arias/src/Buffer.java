import java.util.LinkedList;        //Importacion p' lista enlazada para estructura interna del buffer.
import java.util.Queue;             //Importa la interfaz Queue.

public class Buffer {

    private Queue<Integer> cola = new LinkedList<>();           //Creamos una lista de numeros que funciona como cola.
    private final int CAPACIDAD = 3;                            //Cantidad de elementos que podemos meterle a la cola.

    public synchronized void producir(int valor) {              //synchronized = solo es accesible por un hilo a la vez.
        while (cola.size() == CAPACIDAD) {                      //while para concurrencia. Esto ocurre cuando el buffer está lleno.
            try {
                System.out.println("El buffer se ha llenado!");
                wait();                             // Esperar.
            } catch (InterruptedException e) {                  //Nos informa si ocurre algun tipo de falla al esperar.
                e.printStackTrace();
            }
        }

        cola.add(valor);                            //Cuando hay espacio, agrega el valor a la cola.
        System.out.println("Producido: " + valor);

        notifyAll();                                // Despierta a todos los potenciales consumidores.
    }

    public synchronized int consumir() {                    //synchronized = solo es accesible por un hilo a la vez.
        while (cola.isEmpty()) {                            //Si no hay nada que consumir, espera.
            try {
                System.out.println("El buffer se ha vaciado!");
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int valor = cola.poll();                        //Sacar el valor de la cola.
        System.out.println("Consumido: " + valor);

        notifyAll();                                    //Despierta a todos (productor)
        return valor;
    }
}
