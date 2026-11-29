public class ListaOListaO {
    private NodoNodo primero;
    private NodoNodo ultimo;
    private int tamañoLO;
    public void crear() {
        primero = null;
        ultimo = null;
        tamañoLO = 0;
        System.out.println("Lista doblemente circular inicializada.");
    }
    public boolean estaVacia() {
        return primero == null;
    }
    public void insertar(int dato) {
        NodoNodo nuevo = new NodoNodo(dato); //Ordenamiento a medida que son introducidos los valores
        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
            primero.siguiente = primero;
            primero.anterior = primero;
        } else {
            nuevo.anterior = ultimo;
            nuevo.siguiente = primero;
            ultimo.siguiente = nuevo;
            primero.anterior = nuevo;
            ultimo = nuevo;
        }
        tamañoLO++;
        System.out.println("Elemento " + dato + " insertado.");
    }
    public void eliminarPrimero() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        int eliminado = primero.dato;
        if (primero == ultimo) {
            primero = null;
            ultimo = null;
        } else {
            primero = primero.siguiente;
            primero.anterior = ultimo;
            ultimo.siguiente = primero;
        }
        tamañoLO--;
        System.out.println("1º nodo eliminado: " + eliminado);
    }
    public void eliminarUltimo() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        int eliminado = ultimo.dato;
        if (primero == ultimo) {
            primero = null;
            ultimo = null;
        } else {
            ultimo = ultimo.anterior;
            ultimo.siguiente = primero;
            primero.anterior = ultimo;
        }
        tamañoLO--;
        System.out.println("Ultimo nodo eliminado: " + eliminado);
    }
    public void buscar(int dato) {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        NodoNodo actual = primero;
        int pos = 1;
        do {
            if (actual.dato == dato) {
                System.out.println("Elemento " + dato + " encontrado en la posicion " + pos + ".");
                return;
            }
            actual = actual.siguiente;
            pos++;
        } while (actual != primero);
        System.out.println("Elemento " + dato + " no encontrado en la lista.");
    }
    public void recorrer() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia.");
            return;
        }
        NodoNodo actual = primero;
        System.out.print("Lista Doble Circular: <-> ");
        do {
            System.out.print(actual.dato + " <-> ");
            actual = actual.siguiente;
        } while (actual != primero);
        System.out.println("regresa a " + primero.dato + "");
    }
    public void primerElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Primer elemento: " + primero.dato);
    }
    public void ultimoElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Ultimo elemento: " + ultimo.dato);
    }
    public int obtenerTamanio() {
        return tamañoLO;
    }
}