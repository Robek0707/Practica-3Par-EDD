public class Nodo3e { // Nodo Arbol. Exclusivamente para los Arboles 
    public int dato;
    public Nodo3e izquierdo; //utiliza el movimiento izq y derecha, para los ordenamientos
    public Nodo3e derecho;

    public Nodo3e(int dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}