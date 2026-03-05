public class Main {

    public static void main(String[] args) {

        Buffer buffer = new Buffer();                               //Creamos buffer.
        Thread productor = new Thread(new Productor(buffer));       //Creamos hilo productor y consumidor vinculados con el buffer.
        Thread consumidor = new Thread(new Consumidor(buffer));

        //Hacemos arrancar al productor y consumidor.
        productor.start();
        consumidor.start();
    }
}