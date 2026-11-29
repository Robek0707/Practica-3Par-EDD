public class Nodillo { //Nodo Simple clave para las pilas, colas, listas y listas enlazadas circulares
    public int dato;
    public Nodillo siguiente; //guarda el dato y usa la referencias siguiente 

    public Nodillo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}