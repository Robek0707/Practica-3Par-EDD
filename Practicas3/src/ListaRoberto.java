public class ListaRoberto { //Listas Simples
    private Nodillo primero; //posiciones de la lista
    private Nodillo ultimo;
    private int tamañol;
    public void crear() {
        primero = null;
        ultimo = null;
        tamañol = 0;
        System.out.println("Lista simple iniciada");
    }
    public boolean estaVacia() {
        return primero == null;
    }
    public void insertar(int dato) {
        Nodillo nuevo = new Nodillo(dato); //ordenamiento a medida que se ingresan los datos de la lista
        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamañol++;
        System.out.println("Elemento " + dato + " insertado.");
    }
    public void eliminarPrimero() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }
        int eliminado = primero.dato;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }
        tamañol--;
        System.out.println("Primer nodo eliminado: " + eliminado);
    }
    public void eliminarUltimo() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }
        int eliminado = ultimo.dato;
        if (primero == ultimo) {
            primero = null;
            ultimo = null;
        } else {
            Nodillo actual = primero;
            while (actual.siguiente != ultimo) {
                actual = actual.siguiente;
            }
            actual.siguiente = null;
            ultimo = actual;
        }
        tamañol--;
        System.out.println("Ultimo nodo eliminado: " + eliminado);
    }
    public void buscar(int dato) {
        Nodillo actual = primero;
        int pos = 1; //Inicia buscando en la posicion 1
        while (actual != null) {
            if (actual.dato == dato) {
                System.out.println("Elemento " + dato + " encontrado en la posicion " + pos );
                return;
            }
            actual = actual.siguiente;
            pos++;
        }
        System.out.println("Elemento " + dato + " no esta.");
    }
    public void recorrer() {
        if (estaVacia()) {
            System.out.println("La lista esta vacia");
            return;
        }
        Nodillo actual = primero;
        System.out.print("Lista Simple: ");
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("0 (No hay Elemento)");
    }
    public void primerElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Primer elemento: " + primero.dato);
    }
    public void ultimoElemento() {
        System.out.println(estaVacia() ? "La lista esta vacia." : "Ultimo elemento: " + ultimo.dato);
    }
    public int obtenertamañol() {
        return tamañol;
}   }