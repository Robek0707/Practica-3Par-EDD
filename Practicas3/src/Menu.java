import java.util.Scanner;
public class Menu {
    public static void main(String[] args) {
        Scanner rkrf = new Scanner(System.in);
        PilasRodriguez pila = new PilasRodriguez();
        ColaKarin cola = new ColaKarin();
        ListaRoberto listaSimple = new ListaRoberto();
        ListaLista listaDoble = new ListaLista();
        ListaO listaCircular = new ListaO();
        ListaOListaO listaDobleCircular = new ListaOListaO();
        Arboles arbol = new Arboles();
        int opcionPrincipal;
        do {
            System.out.println("==========================================");
            System.out.println("          ESTRUCTURAS DE DATOS");
            System.out.println("==========================================");
            System.out.println("1. Estaticas");
            System.out.println("2. Dinamicas");
            System.out.println("0. Salir");
            opcionPrincipal = leerEntero(rkrf, "Seleccione una opcion: "); 
            switch (opcionPrincipal) {
                case 1:
                    menuE(rkrf);
                    break;
                case 2:
                    menuDs(rkrf, pila, cola, listaSimple, listaDoble, listaCircular, listaDobleCircular, arbol);
                    break;
                case 0:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcionPrincipal != 0);
        rkrf.close();
    }
    private static void menuE(Scanner rkrf) {
        int opcion;
        do {
            System.out.println("--- Estaticas ---");
            System.out.println("1. Burbuja");
            System.out.println("2. Seleccion");
            System.out.println("3. Insercion");
            System.out.println("0. Regresar");
            opcion = leerEntero(rkrf, "Seleccione un metodo de ordenamiento: ");
            if (opcion >= 1 && opcion <= 3) {
                int[] arreglo = Estaticas.capturarArreglo(rkrf);
                System.out.print("Arreglo original: ");
                Estaticas.imprimirArreglo(arreglo);
                switch (opcion) { //Aqui solo manda a llamar los metodos en Estaticas
                    case 1:
                        Estaticas.burbuja(arreglo);
                        System.out.print("Ordenado por Burbuja: ");
                        break;
                    case 2:
                        Estaticas.seleccion(arreglo);
                        System.out.print("Ordenado por Seleccion: ");
                        break;
                    case 3:
                        Estaticas.insercion(arreglo);
                        System.out.print("Ordenado por Insercion: ");
                        break;
                }
                Estaticas.imprimirArreglo(arreglo);
            } else if (opcion != 0) {
                System.out.println("Opcion erronea.");
            }
        } while (opcion != 0);
    }
    private static void menuDs(Scanner rkrf, PilasRodriguez pila, ColaKarin cola,
                                      ListaRoberto ListaSim, ListaLista ListaDos,
                                      ListaO ListaCircu, ListaOListaO ListaDosCircu,
                                      Arboles arbol) {
        int opcion;
        do {
            System.out.println("--- Dinamicas ---");
            System.out.println("1. Pilas");
            System.out.println("2. Colas");
            System.out.println("3. Listas");
            System.out.println("4. Arboles");
            System.out.println("0. Volver al menu principal");
            opcion = leerEntero(rkrf, "Seleccione: ");
            switch (opcion) {
                case 1:
                    menuPilas(rkrf, pila);
                    break;
                case 2:
                    menuColas(rkrf, cola);
                    break;
                case 3:
                    menuListas(rkrf, ListaSim, ListaDos, ListaCircu, ListaDosCircu);
                    break;
                case 4:
                    menuArboles(rkrf, arbol);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }
    private static void menuPilas(Scanner rkrf, PilasRodriguez pila) {
        int opcion;
        do {
            System.out.println("--- PILAS ---");
            System.out.println("1. Crear pila");
            System.out.println("2. Agregar a la Pila");
            System.out.println("3. Quitar de la Pila");
            System.out.println("4. Pila vacia???");
            System.out.println("5. Pila llena?");
            System.out.println("6. Limpiar la pila");
            System.out.println("7. Ver cual es la Cima de la pila");
            System.out.println("8. Ver el Fondo de lapila");
            System.out.println("9. Tamaño");
            System.out.println("0. Volver");
            opcion = leerEntero(rkrf, "Seleccione una operacion: ");
            if (opcion > 1 && opcion <= 9 && !pila.estaCreada()) {
                System.out.println("Primero debe crear una pila.");
                continue;
            }
            switch (opcion) {
                case 1:
                    int cap = leerEntero(rkrf, "Ingrese la capacidad maxima : ");
                    while (cap <= 0) { //Esto si es que en capacidad ingresan 0
                        cap = leerEntero(rkrf, "La capacidad debe ser mayor a 0: ");
                    }
                    pila.crearPila(cap);
                    break;
                case 2:
                    int dato = leerEntero(rkrf, "Ingrese el valor por añadir: ");
                    pila.push(dato);
                    break;
                case 3:
                    pila.pop();
                    break;
                case 4:
                    System.out.println(pila.pilaVacia() ? "La pila esta vacia." : "La pila NO esta vacia.");
                    break;
                case 5:
                    System.out.println(pila.pilaLlena() ? "La pila esta llena." : "La pila esta incompleta.");
                    break;
                case 6:
                    pila.limpiarPila();
                    break;
                case 7:
                    pila.mostrarCima();
                    break;
                case 8:
                    pila.mostrarFondo();
                    break;
                case 9:
                    System.out.println("Tamaño de la pila: " + pila.obtenertamañop());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }
    private static void menuColas(Scanner rkrf, ColaKarin cola) {
        int opcion;
        do {
            System.out.println("--- Colas ---");
            System.out.println("1. Crear cola");
            System.out.println("2. Añadir a la Cola");
            System.out.println("3. Quitar");
            System.out.println("4. Cola vacia?");
            System.out.println("5. Cola llena?");
            System.out.println("6. Ver el Frente");
            System.out.println("7. Ver el Ultimo");
            System.out.println("8. Tamaño");
            System.out.println("0. Volver");
            opcion = leerEntero(rkrf, "Elija: ");
            if (opcion > 1 && opcion <= 8 && !cola.estaCreada()) {
                System.out.println("Primero debe crear una cola");
                continue;
            }
            switch (opcion) {
                case 1:
                    int cap = leerEntero(rkrf, "Ingrese la capacidad maxima : ");
                    while (cap <= 0) {
                        cap = leerEntero(rkrf, "La capacidad debe ser mayor a 0: ");
                    }
                    cola.crearCola(cap);
                    break;
                case 2:
                    int dato = leerEntero(rkrf, "valor a insertar: ");
                    cola.insertar(dato);
                    break;
                case 3:
                    cola.quitar();
                    break;
                case 4:
                    System.out.println(cola.colavacia() ? "La cola esta vacia." : "La cola NO esta vacia.");
                    break;
                case 5:
                    System.out.println(cola.colallena() ? "La cola esta llena." : "La cola NO esta llena.");
                    break;
                case 6:
                    cola.mostrarFrente();
                    break;
                case 7:
                    cola.mostrarUltimo();
                    break;
                case 8:
                    System.out.println("Tamaño de la cola: " + cola.obtenertamañoc());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }
    private static void menuListas(Scanner rkrf, ListaRoberto ListaSim, ListaLista ListaDos,
                                   ListaO ListaCircu, ListaOListaO ListaDosCircu) {
        int tipo;
        do {
            System.out.println("--- Lista de Listas ---");
            System.out.println("1. Lista simple");
            System.out.println("2. Lista doblemente enlazada");
            System.out.println("3. Lista enlazada circular");
            System.out.println("4. Lista doblemente circular");
            System.out.println("0. Volver");
            tipo = leerEntero(rkrf, "Seleccione el tipo de lista: ");
            switch (tipo) {
                case 1:
                    menuListaSimple(rkrf, ListaSim);
                    break;
                case 2:
                    menuListaDoble(rkrf, ListaDos);
                    break;
                case 3:
                    menuListaCircular(rkrf, ListaCircu);
                    break;
                case 4:
                    menuListaDobleCircular(rkrf, ListaDosCircu);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (tipo != 0);
    }
    private static void menuListaSimple(Scanner rkrf, ListaRoberto lista) {
        int op;
        do {
            System.out.println("--- LISTA SIMPLE ---");
            System.out.println("1. Crear una Lista");
            System.out.println("2. Añadir a la lista");
            System.out.println("3. Eliminar el primer nodo");
            System.out.println("4. Eliminar ultimo nodo");
            System.out.println("5. Buscar");
            System.out.println("6. Recorrer");
            System.out.println("7. Comprobar si esta vacia");
            System.out.println("8. Ver 1º elemento");
            System.out.println("9. Ver el Ultimo elemento");
            System.out.println("10. Tamaño de la lista");
            System.out.println("0. Volver");
            op = leerEntero(rkrf, "Seleccione una operacion: ");
            switch (op) {
                case 1:
                    lista.crear();
                    break;
                case 2:
                    lista.insertar(leerEntero(rkrf, "Ingrese el numero a insertar: "));
                    break;
                case 3:
                    lista.eliminarPrimero();
                    break;
                case 4:
                    lista.eliminarUltimo();
                    break;
                case 5:
                    lista.buscar(leerEntero(rkrf, "Ingrese el valor por buscar: "));
                    break;
                case 6:
                    lista.recorrer();
                    break;
                case 7:
                    System.out.println(lista.estaVacia() ? "La lista esta vacia." : "La lista NO esta vacia.");
                    break;
                case 8:
                    lista.primerElemento();
                    break;
                case 9:
                    lista.ultimoElemento();
                    break;
                case 10:
                    System.out.println("Tamaño de la lista: " + lista.obtenertamañol());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (op != 0);
    }
    private static void menuListaDoble(Scanner rkrf, ListaLista lista) {
        int op;
        do {
            System.out.println("\n--- Lista doblemente enlazada ---");
            System.out.println("1. Crear Lista^2");
            System.out.println("2. Insertar en la lista");
            System.out.println("3. Eliminar el primer nodo");
            System.out.println("4. Eliminar el ultimo nodo");
            System.out.println("5. Buscar");
            System.out.println("6. Recorrer");
            System.out.println("7. Comprobar si esta vacia");
            System.out.println("8. Ver Primer elemento");
            System.out.println("9. Ver Ultimo elemento");
            System.out.println("10. Tamaño de la lista");
            System.out.println("0. Volver");
            op = leerEntero(rkrf, "Seleccione una operacion: ");
            switch (op) {
                case 1:
                    lista.crear();
                    break;
                case 2:
                    lista.insertar(leerEntero(rkrf, "Ingrese el valor deseado: "));
                    break;
                case 3:
                    lista.eliminarPrimero();
                    break;
                case 4:
                    lista.eliminarUltimo();
                    break;
                case 5:
                    lista.buscar(leerEntero(rkrf, "Ingrese el valor a buscar: "));
                    break;
                case 6:
                    lista.recorrer();
                    break;
                case 7:
                    System.out.println(lista.estaVacia() ? "La lista SI esta vacia." : "La lista NO esta vacia.");
                    break;
                case 8:
                    lista.primerElemento();
                    break;
                case 9:
                    lista.ultimoElemento();
                    break;
                case 10:
                    System.out.println("Tamaño de la lista: " + lista.obtenerTamanio());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }
    private static void menuListaCircular(Scanner rkrf, ListaO lista) {
        int op;
        do {
            System.out.println("--- Lista O Enlazada ---");
            System.out.println("1. Crear Una ListaE");
            System.out.println("2. Agregar a la lsita");
            System.out.println("3. Eliminar 1º nodo");
            System.out.println("4. Eliminar ultimo nodo");
            System.out.println("5. Buscar");
            System.out.println("6. Recorrer");
            System.out.println("7. Comprobar si esta vacia");
            System.out.println("8. 1º elemento");
            System.out.println("9. Ultimo elemento");
            System.out.println("10. Tamaño de la lista");
            System.out.println("11. Regresar");
            op = leerEntero(rkrf, "Seleccione una operacion: ");
            switch (op) {
                case 1:
                    lista.crear();
                    break;
                case 2:
                    lista.insertar(leerEntero(rkrf, "Ingrese el valor : "));
                    break;
                case 3:
                    lista.eliminarPrimero();
                    break;
                case 4:
                    lista.eliminarUltimo();
                    break;
                case 5:
                    lista.buscar(leerEntero(rkrf, "Ingrese el valor por buscar: "));
                    break;
                case 6:
                    lista.recorrer();
                    break;
                case 7:
                    System.out.println(lista.estaVacia() ? "La lista esta vacia." : "La lista NO esta vacia.");
                    break;
                case 8:
                    lista.primerElemento();
                    break;
                case 9:
                    lista.ultimoElemento();
                    break;
                case 10:
                    System.out.println("Tamaño de la lista: " + lista.obtenerTamanio());
                    break;
                case 11:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (op != 11);
    }
    private static void menuListaDobleCircular(Scanner rkrf, ListaOListaO lista) {
        int op;
        do {
            System.out.println("--- LISTA DOBLEMENTE CIRCULAR ---");
            System.out.println("1. Crear una lista");
            System.out.println("2. Insertar a esta");
            System.out.println("3. Eliminar el 1º nodo");
            System.out.println("4. Eliminar ultimo nodo");
            System.out.println("5. Buscar");
            System.out.println("6. Empujar");
            System.out.println("7. Comprobar si esta vacia");
            System.out.println("8. 1º elemento");
            System.out.println("9. Ultimo elemento");
            System.out.println("10. Tamaño de la lista");
            System.out.println("0. Volver");
            op = leerEntero(rkrf, "Seleccione una operacion: ");
            switch (op) {
                case 1:
                    lista.crear();
                    break;
                case 2:
                    lista.insertar(leerEntero(rkrf, "Ingrese el valor entero: "));
                    break;
                case 3:
                    lista.eliminarPrimero();
                    break;
                case 4:
                    lista.eliminarUltimo();
                    break;
                case 5:
                    lista.buscar(leerEntero(rkrf, "Ingrese lo que desea buscar: "));
                    break;
                case 6:
                    lista.recorrer();
                    break;
                case 7:
                    System.out.println(lista.estaVacia() ? "La lista esta vacia." : "La lista no esta vacia.");
                    break;
                case 8:
                    lista.primerElemento();
                    break;
                case 9:
                    lista.ultimoElemento();
                    break;
                case 10:
                    System.out.println("Tamaño: " + lista.obtenerTamanio());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }
    private static void menuArboles(Scanner rkrf, Arboles arbol) {
        int opcion;
        do {
            System.out.println("--- Arboles ---");
            System.out.println("1. Crear Arbol");
            System.out.println("2. Agregar al Arbol");
            System.out.println("3. Arbol vacio???");
            System.out.println("4. Recorrer en el arbol");
            System.out.println("5. Ver arbol");
            System.out.println("0. Volver");
            opcion = leerEntero(rkrf, "Seleccione una operacion: ");
            switch (opcion) {
                case 1:
                    arbol.crear();
                    break;
                case 2:
                    int dato = leerEntero(rkrf, "Ingrese el valor a insertar en el arbol: ");
                    arbol.insertar(dato);
                    break;
                case 3:
                    System.out.println(arbol.arbolVacio() ? "El arbol esta vacio." : "El arbol NO esta vacio.");
                    break;
                case 4:
                    arbol.recorrerArbol();
                    break;
                case 5:
                    arbol.verArbol();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }
    public static int leerEntero(Scanner rkr, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = rkr.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida.");
}   }   }   }