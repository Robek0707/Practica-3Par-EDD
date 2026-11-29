import java.util.Scanner;
public class Estaticas {
    public static int[] capturarArreglo(Scanner sc) {
        int n = Menu.leerEntero(sc, "Ingrese el tamaño : ");
        while (n <= 0) {
            n = Menu.leerEntero(sc, "El tamaño debe ser mayor a 0. Intente de nuevo: ");
        }
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            arreglo[i] = Menu.leerEntero(sc, "Elemento [" + i + "]: ");
        }
        return arreglo;
    }
    public static void imprimirArreglo(int[] arreglo) {
        System.out.print("[ ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println(" ]");
    }
    //Metodo Burbuja
    public static void burbuja(int[] arreglo) { 
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
    }   }   }   }
    //Metodo de Seleccion
    public static void seleccion(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            int IdMin = i;
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j] < arreglo[IdMin]) {
                    IdMin = j;
            }   }
            int temp = arreglo[IdMin];
            arreglo[IdMin] = arreglo[i];
            arreglo[i] = temp;
    }   }
    //Metodo de Insercion
    public static void insercion(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            int j = i - 1;
            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }
            arreglo[j + 1] = clave;
}   }   }