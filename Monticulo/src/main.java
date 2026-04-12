import java.util.ArrayList;
import java.util.Scanner;

public class main {

    static MinHeap heap = new MinHeap();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {

        int opcion;

        do {
            System.out.println("\n===== MENÚ MIN HEAP =====");
            System.out.println("1. Insertar valor");
            System.out.println("2. Ver mínimo");
            System.out.println("3. Eliminar mínimo");
            System.out.println("4. Mostrar heap");
            System.out.println("5. Heapify");
            System.out.println("6. Salir");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    insertarValor();
                    break;
                case 2:
                    verMinimo();
                    break;
                case 3:
                    eliminarMinimo();
                    break;
                case 4:
                    mostrarHeap();
                    break;
                case 5:
                    hacerHeapify();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 6);
    }

    public static void insertarValor() {
        System.out.print("Ingrese valor: ");
        int valor = leerEntero();

        heap.insertar(valor);

        System.out.println("Valor insertado");
    }

    public static void verMinimo() {
        try {
            System.out.println("Mínimo: " + heap.peek());
        } catch (Exception e) {
            System.out.println("Heap vacío");
        }
    }

    public static void eliminarMinimo() {
        try {
            int eliminado = heap.eliminarMin();
            System.out.println("Eliminado: " + eliminado);
        } catch (Exception e) {
            System.out.println("Heap vacío");
        }
    }

    public static void mostrarHeap() {
        System.out.println("Heap actual:");
        System.out.println(heap.getHeap());
    }

    public static void hacerHeapify() {

        System.out.println("Ingrese números separados por espacio:");

        sc.nextLine();
        String linea = sc.nextLine();

        String[] numeros = linea.split(" ");
        ArrayList<Integer> lista = new ArrayList<>();

        for (String num : numeros) {
            lista.add(Integer.parseInt(num));
        }

        heap.heapify(lista);

        System.out.println("Heap creado correctamente");
    }

    public static int leerEntero() {
        while (!sc.hasNextInt()) {
            System.out.println("Ingrese un número válido:");
            sc.next();
        }
        return sc.nextInt();
    }
}
