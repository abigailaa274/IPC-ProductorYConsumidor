//clase hilo consumidor
public class Consumidor implements Runnable {   //Runnable = interfaz que permite que un objeto pueda ejecutarse como un hilo.

    private Buffer buffer;          //Asignamos un espacio en el que referenciar el buffer compartido.

    public Consumidor(Buffer buffer) {      //Para construir un consumidor, necesitamos un buffer.
        this.buffer = buffer;                  //Referenciamos el buffer que recibimos de Main.
    }

    @Override                       //el metodo que viene sobrescribe un metodo de la interfaz Runnable.
    public void run() {
        for (int i = 0; i <= 7; i++) {
            buffer.consumir();                        //Metodo que quita valores del buffer.
            try {
                Thread.sleep(900);              //Mas lento que el productor.
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
