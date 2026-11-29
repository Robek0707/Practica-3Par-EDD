public class Arboles { //Funcionamiento del Arbol
    private Nodo3e raiz;
    public void crear() {
        raiz = null;
        System.out.println("Arbol comenzado.");
    }
    public boolean arbolVacio() {
        return raiz == null;
    }
    public void insertar(int dato) {
        raiz = insertarRecursivo(raiz, dato);
        System.out.println("Nodo " + dato + " agregado en el arbol.");
    }
    private Nodo3e insertarRecursivo(Nodo3e actual, int dato) {
        if (actual == null) {
            return new Nodo3e(dato);
        }
        if (dato < actual.dato) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, dato);
        } else if (dato > actual.dato) {
            actual.derecho = insertarRecursivo(actual.derecho, dato);
        } else {
            System.out.println("El num. " + dato + " ya existe.");
        }
        return actual;
    }
    public void verArbol() {
        if (arbolVacio()) {
            System.out.println("El arbol esta vacio.");
            return;
        }
        System.out.println("Estructura del arbol:");
        mostrarEstructura(raiz, "", "Raiz: ");
    }
    private void mostrarEstructura(Nodo3e nodo, String espacio, String rama) {
        if (nodo != null) {
            mostrarEstructura(nodo.derecho, espacio + "    ", "Der: ");
            System.out.println(espacio + rama + nodo.dato);
            mostrarEstructura(nodo.izquierdo, espacio + "    ", "Izq: ");
    }   }
    public void recorrerArbol() {
        if (arbolVacio()) {
            System.out.println("El arbol esta vacio.");
            return;
        }
        System.out.print("Inorden (Izq-Raiz-Der): "); inorden(raiz);
        System.out.println();
        System.out.print("Preorden (Raiz-Izq-Der): "); preorden(raiz);
        System.out.println();
        System.out.print("Postorden (Izq-Der-Raiz): "); postorden(raiz);
        System.out.println();
    }
     //Ordenamiento de los Arboles
    private void inorden(Nodo3e nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            inorden(nodo.derecho);
    }   }
    private void preorden(Nodo3e nodo) {
        if (nodo != null) {
            System.out.print(nodo.dato + " ");
            preorden(nodo.izquierdo);
            preorden(nodo.derecho);
    }   }
    private void postorden(Nodo3e nodo) {
        if (nodo != null) {
            postorden(nodo.izquierdo);
            postorden(nodo.derecho);
            System.out.print(nodo.dato + " ");
}   }   }