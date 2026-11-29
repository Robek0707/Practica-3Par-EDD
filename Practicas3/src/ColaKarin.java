public class ColaKarin { //Cola
    private Nodillo frente; //Aqui llama al primero 
    private Nodillo ultimo; //ultimo
    private int tamañoc;
    private int capacidadMaxima;
    private boolean creada;
    //Aqui repitiendo la estructura de la Pila
    public ColaKarin() {
        this.creada = false;
    }
    public void crearCola(int capacidad) {
        this.frente = null;
        this.ultimo = null;
        this.tamañoc = 0;
        this.capacidadMaxima = capacidad;
        this.creada = true;
        System.out.println("Cola creada con capacidad de " + capacidad + " elementos.");
    }
    public boolean estaCreada() {
        return creada;
    }
    public boolean colavacia() {
        return frente == null;
    }
    public boolean colallena() {
        return tamañoc >= capacidadMaxima;
    }
    public void insertar(int dato) {
        if (colallena()) {
            System.out.println("La cola esta llena.");
            return;
        }
        Nodillo nuevo = new Nodillo(dato);
        if (colavacia()) {
            frente = nuevo; //al ser una cola el frente es el ultimo al agregar un nuevo dato
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo; //aqui recorre los nuevos a ultimo
            ultimo = nuevo;
        }
        tamañoc++; //aumenta el tamañoc de la cola
        System.out.println("Elemento " + dato + " insertado al final.");
    }
    public void quitar() {
        if (colavacia()) {
            System.out.println("La cola esta vacia.");
            return;
        }
            int eliminado = frente.dato;
            frente = frente.siguiente;
            tamañoc--;
                if (frente == null) {
                ultimo = null;
        }
        System.out.println("Eliminado del frente: " + eliminado);
    }
    public void mostrarFrente() {
        if (colavacia()) {
            System.out.println("La cola esta vacia.");
        } else {
            System.out.println("Frente de la cola: " + frente.dato);
    }   }
    public void mostrarUltimo() {
        if (colavacia()) {
            System.out.println("La cola esta vacia.");
        } else {
            System.out.println("Ultimo de la cola: " + ultimo.dato);
    }   }
    public int obtenertamañoc() {
        return tamañoc;
}   }