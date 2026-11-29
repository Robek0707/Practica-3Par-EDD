public class NodoNodo { //Nodo Doble. Exclusivo para la Lista Doble , y la Lista Doblemente Circular
    public int dato;    //Contiene el siguiente y anterior para enlazar en ambos sentidos
    public NodoNodo siguiente;
    public NodoNodo anterior;

    public NodoNodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
        this.anterior = null;
    }
}