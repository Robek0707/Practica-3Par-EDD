// Clase que representa una Lista Enlazada Circular (el último nodo apunta de vuelta al primero)
public class ListaO {
    private Nodillo primero; // Apunta al primer nodo 
    private Nodillo ultimo;  // Apunta al último nodo 
    private int tamanio;     
    public void crear() {
        primero = null;
        ultimo = null;
        tamanio = 0;
        System.out.println("Lista enlazada circular iniciada.");
    }
    public boolean estaVacia() {
        return primero == null;// Devuelve true si no hay elementos en la lista
    }
    // Agrega un nuevo número al final de la lista
    public void insertar(int dato) {
        Nodillo nuevo = new Nodillo(dato);
        if (estaVacia()) {
            // Si está vacía, el nuevo nodo es el primero, el último y se apunta a sí mismo
            primero = nuevo;
            ultimo = nuevo;
            ultimo.siguiente = primero;
        } else {
            // Si ya hay datos, se conecta después del último y apunta al primero para cerrar el círculo
            ultimo.siguiente = nuevo;
            nuevo.siguiente = primero;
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
        } else { // El segundo pasa a ser el primero y el último apunta al nuevo primero
            primero = primero.siguiente;
            ultimo.siguiente = primero;
        }
        tamanio--;
        System.out.println("Primer nodo eliminado: " + eliminado);
    }
    public void eliminarUltimo() {// Borra el ultimo elemento de la lista
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        int eliminado = ultimo.dato;
        if (primero == ultimo) { // Si solo había 1 elemento, queda vacía
            primero = null;
            ultimo = null;
        } else {
            // Recorre la lista hasta encontrar el penúltimo nodo
            Nodillo actual = primero;
            while (actual.siguiente != ultimo) {
                actual = actual.siguiente;
            }
            // El penúltimo ahora apunta al primero y se convierte en el nuevo último
            actual.siguiente = primero;
            ultimo = actual;
        }
        tamanio--;
        System.out.println("Ultimo nodo eliminado: " + eliminado);
    }

    // Busca un número en la lista e indica su posición
    public void buscar(int dato) {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        Nodillo actual = primero;
        int pos = 1;
        do {// Recorre nodo por nodo hasta dar la vuelta completa (volver a 'primero')
            if (actual.dato == dato) {
                System.out.println("Elemento " + dato + " encontrado en la posicion " + pos + ".");
                return;
            }
            actual = actual.siguiente;
            pos++;
        } while (actual != primero);
        System.out.println("Elemento " + dato + " no encontrado en la lista.");
    }
    // Muestra todos los elementos de la lista en pantalla
    public void recorrer() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        Nodillo actual = primero;
        System.out.print("Lista Circular: ");
        do {// Imprime cada dato hasta dar la vuelta completa
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        } while (actual != primero);
        System.out.println("regresa a " + primero.dato + "");
    }
    public void primerElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Primer elemento: " + primero.dato);
    }
    public void ultimoElemento() { // Muestra cual es el último elemento 
        System.out.println(estaVacia() ? "La lista esta vacia." : "Ultimo elemento: " + ultimo.dato);
    }
    public int obtenerTamanio() {// Devuelve cuantos elementos tiene la lista
        return tamanio;
}   }
