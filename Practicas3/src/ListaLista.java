// Clase que representa una Lista Doblemente Enlazada (cada nodo apunta al siguiente y al anterior)
public class ListaLista {
    private NodoNodo primero; // Apunta al primer nodo de la lista
    private NodoNodo ultimo;  // Apunta al último nodo de la lista
    private int tamanio;      // Guarda la cantidad de elementos actuales
    public void crear() {
        primero = null;
        ultimo = null;
        tamanio = 0;
        System.out.println("Lista doblemente enlazada comenzada.");
    }
    public boolean estaVacia() {// Devuelve Cierto si NO hay elementos en la lista
        return primero == null;
    }
    public void insertar(int dato) {
        NodoNodo nuevo = new NodoNodo(dato);
        if (estaVacia()) {// Si está vacía, el nuevo nodo es el primero y el último
            primero = nuevo;
            ultimo = nuevo;
        } else {// Conecta el último actual con el nuevo en ambos sentidos y actualiza 'ultimo'
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            ultimo = nuevo;
        }
        tamanio++;
        System.out.println("Elemento " + dato + " insertado.");
    }
    public void eliminarPrimero() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        int eliminado = primero.dato;
        if (primero == ultimo) { // Si solo había 1 elemento, la lista queda vacía
            primero = null;
            ultimo = null;
        } else { // El segundo pasa a ser el primero y se corta su enlace hacia atrás
            primero = primero.siguiente;
            primero.anterior = null;
        }
        tamanio--;
        System.out.println("Primer nodo eliminado: " + eliminado);
    }
    public void eliminarUltimo() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        int eliminado = ultimo.dato;
        if (primero == ultimo) { // Si solo había 1 elemento, queda vacía
            primero = null;
            ultimo = null;
        } else { // Retrocede directamente al penúltimo por el enlace 'anterior' y corta el enlace hacia adelante
            ultimo = ultimo.anterior;
            ultimo.siguiente = null;
        }
        tamanio--;
        System.out.println("Ultimo nodo eliminado: " + eliminado);
    }
    // Busca un número en la lista e indica su posición
    public void buscar(int dato) {
        NodoNodo actual = primero;
        int pos = 1;
        while (actual != null) {   // Recorre nodo por nodo hasta llegar al final
            if (actual.dato == dato) {
                System.out.println("Elemento " + dato + " encontrado en " + pos + ".");
                return;
            }
            actual = actual.siguiente;
            pos++;
        }
        System.out.println("Elemento " + dato + " no encontrado.");
    }
    public void recorrer() {  // Muestra todos los elementos de la lista de principio a fin
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        NodoNodo actual = primero;
        System.out.print("Lista Doble: 0 <-> ");
        while (actual != null) { // Imprime cada dato conectado en doble sentido hasta llegar a 0
            System.out.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        }
        System.out.println("0");
    }
    public void primerElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Primer elemento: " + primero.dato);
    }
    public void ultimoElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Ultimo elemento: " + ultimo.dato);
    }
    public int obtenerTamanio() {
        return tamanio;
}   }