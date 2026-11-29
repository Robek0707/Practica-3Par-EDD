public class PilasRodriguez { //Pilas con los Nodos Sencillos
    private Nodillo cima; //Aqui asigna la cima (tope) y el fondo de la Pila
    private Nodillo fondo; 
    private int tamañop; //Aqui se asigna el tamañop que tendra la pila
    private int lleno; //Este nos sirve para la parte de verificar si es que la pila esta Llena
    private boolean creada;

    public PilasRodriguez() {
        this.creada = false;
    }
    public void crearPila(int capacidad) {
        this.cima = null; //
        this.fondo = null;
        this.tamañop = 0;
        this.lleno = capacidad;
        this.creada = true;
        System.out.println("Pila con capacidad de " + capacidad + " numeros.");
    }
    public boolean estaCreada() {
        return creada;
    }
    public boolean pilaVacia() { //Si la cima tiene nulos elementos (0)
        return cima == null;
    }
    public boolean pilaLlena() { //compara la variable tamañop con la de lleno para verificar si esta llena la pila
        return tamañop >= lleno;
    }
    public void push(int dato) {
        if (pilaLlena()) {
            System.out.println("Error: La pila esta llena ");
            return;
        }
        Nodillo nuevo = new Nodillo(dato); //Aqui va creando la Pila
        if (pilaVacia()) {
            cima = nuevo;
            fondo = nuevo;
        } else {
            nuevo.siguiente = cima;
            cima = nuevo;
        }
        tamañop++; //contador para verificar la cantidad de elementos
        System.out.println("Numero " + dato + " insertado en la cima.");
    }
    public void pop() {
        if (pilaVacia()) {
            System.out.println("Error: La pila esta vacia.");
            return;
        }
        int eliminado = cima.dato;
        cima = cima.siguiente;
        tamañop--;
        if (cima == null) {
            fondo = null;
        }
        System.out.println("Elemento eliminado de la cima: " + eliminado);
    }
    public void limpiarPila() {
        cima = null;
        fondo = null;
        tamañop = 0;
        System.out.println("La pila ha sido vaciada por completo.");
    }
    public void mostrarCima() {
        if (pilaVacia()) {
            System.out.println("La pila esta vacia.");
        } else {
            System.out.println("Cima de la pila: " + cima.dato);
    }   }
    public void mostrarFondo() {
        if (pilaVacia()) {
            System.out.println("La pila esta vacia.");
        } else {
            System.out.println("Fondo de la pila: " + fondo.dato);
    }   }
    public int obtenertamañop() {
        return tamañop;
}   }