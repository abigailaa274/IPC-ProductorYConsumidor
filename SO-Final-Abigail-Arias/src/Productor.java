//clase hilo productor
//creacion de hilo de productor
public class Productor implements Runnable {        //Runnable = interfaz que permite que un objeto pueda ejecutarse como un hilo.

    private Buffer buffer;          //Asignamos un espacio en el que referenciar el buffer compartido.

    public Productor(Buffer buffer) {    //Para construir un productor, necesitamos un buffer.
        this.buffer = buffer;              //Referenciamos el buffer que recibimos de Main.
    }
    @Override                       //el metodo que viene sobrescribe un metodo de la interfaz Runnable.

    public void run() {             //Metodo del productor que "produce" valores ordenados.
        for (int i = 0; i <= 7; i++) {
            buffer.producir(i);     //Llama al metodo producir del buffer, y le carga el valor.
            try {
                Thread.sleep(300); //Simulamos tiempo de produccion.

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
