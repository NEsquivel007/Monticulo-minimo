import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MinHeap {

    // Arreglo que representa el montículo (casilla 0 = raíz)
    private List<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    // ---------------- MÉTODOS PÚBLICOS ESENCIALES ----------------

    
    public void insertar(int valor) {
        heap.add(valor);                    // Insertar al final
        upHeapify(heap.size() - 1);         // Subir mientras sea menor que su padre
    }

     // eliminarMin():
    public Integer eliminarMin() {
        if (heap.isEmpty()) {
            return null;
        }

        int min = heap.get(0);

        // Si solo hay un elemento, se elimina y listo
        if (heap.size() == 1) {
            heap.remove(0);
            return min;
        }

        // 1) Mover el último elemento a la raíz
        int ultimo = heap.remove(heap.size() - 1);
        heap.set(0, ultimo);

        // 2) Restaurar propiedad de montículo hacia abajo
        downHeapify(0);

        return min;
    }

    /**
     * peek():
     * Retorna la raíz sin eliminarla.
     */
    public Integer peek() {
        if (heap.isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    /**
     * heapify():
     * Recibe un arreglo desordenado y lo convierte en un montículo mínimo.
     */
    public void heapify(int[] array) {
        // 1) Limpiar el heap actual
        heap.clear();

        // 2) Copiar todos los elementos del arreglo
        for (int valor : array) {
            heap.add(valor);
        }

        // 3) Aplicar el algoritmo de heapify de abajo hacia arriba
        int n = heap.size();
        // Último índice con hijos: (n - 2) / 2
        for (int i = (n - 2) / 2; i >= 0; i--) {
            downHeapify(i);
        }
    }

    // ---------------- (upHeapify / downHeapify) ----------------

    /**
     * upHeapify():
     */
    private void upHeapify(int index) {
        while (index > 0) {
            int padre = (index - 1) / 2;

            if (heap.get(index) < heap.get(padre)) {
                swap(index, padre);
                index = padre; // seguir subiendo
            } else {
                break; // ya cumple la propiedad de montículo
            }
        }
    }

    /**
     * downHeapify():
     * Baja el elemento en la posición 'index' intercambiándolo con su hijo menor
     */
    private void downHeapify(int index) {
        int n = heap.size();

        while (true) {
            int hijoIzq = 2 * index + 1;
            int hijoDer = 2 * index + 2;
            int menor = index;

            // Comparar con hijo izquierdo
            if (hijoIzq < n && heap.get(hijoIzq) < heap.get(menor)) {
                menor = hijoIzq;
            }

            // Comparar con hijo derecho
            if (hijoDer < n && heap.get(hijoDer) < heap.get(menor)) {
                menor = hijoDer;
            }

            // Si el más pequeño no es el actual, intercambiar y seguir
            if (menor != index) {
                swap(index, menor);
                index = menor;
            } else {
                // Ya cumple la propiedad de min-heap
                break;
            }
        }
    }

    /**
     * Intercambia los elementos en las posiciones i y j del arreglo.
     */
    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    // ---------------- MÉTODOS DE APOYO (NO OBLIGATORIOS PERO ÚTILES) ----------------

    /**
     * Indica si el montículo está vacío.
     */
    public boolean estaVacio() {
        return heap.isEmpty();
    }

    /**
     * Retorna el número de elementos en el montículo.
     */
    public int size() {
        return heap.size();
    }

    /**
     * Imprime el contenido del heap como arreglo.
     */
    public void imprimirHeap() {
        System.out.println(heap);
    }

    // ---------------- MAIN Y MENÚ EN LA MISMA CLASE ----------------

    public static void main(String[] args) {
        MinHeap minHeap = new MinHeap();
        menu(minHeap);
    }

    public static void menu(MinHeap minHeap) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENÚ MONTÍCULO MÍNIMO (MIN-HEAP) =====");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver mínimo (peek)");
            System.out.println("4. Heapify desde arreglo");
            System.out.println("5. Mostrar montículo (como arreglo)");
            System.out.println("6. Salir");
            System.out.print("Digite una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Opción inválida, digite un número: ");
                scanner.next();
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Digite el valor entero a insertar: ");
                    while (!scanner.hasNextInt()) {
                        System.out.print("Valor inválido, digite un entero: ");
                        scanner.next();
                    }
                    int valor = scanner.nextInt();
                    minHeap.insertar(valor);
                    System.out.println("Elemento insertado correctamente.");
                }

                case 2 -> {
                    Integer min = minHeap.eliminarMin();
                    if (min == null) {
                        System.out.println("El montículo está vacío, no hay mínimo que eliminar.");
                    } else {
                        System.out.println("Mínimo eliminado: " + min);
                    }
                }

                case 3 -> {
                    Integer minPeek = minHeap.peek();
                    if (minPeek == null) {
                        System.out.println("El montículo está vacío.");
                    } else {
                        System.out.println("Mínimo actual (sin eliminar): " + minPeek);
                    }
                }

                case 4 -> {
                    System.out.print("¿Cuántos elementos tendrá el arreglo a heapificar? ");
                    int n;
                    while (true) {
                        if (scanner.hasNextInt()) {
                            n = scanner.nextInt();
                            if (n > 0) break;
                            System.out.print("Debe ser un número positivo, intente de nuevo: ");
                        } else {
                            System.out.print("Valor inválido, digite un entero positivo: ");
                            scanner.next();
                        }
                    }

                    int[] arreglo = new int[n];
                    System.out.println("Digite los " + n + " valores enteros del arreglo:");
                    for (int i = 0; i < n; i++) {
                        System.out.print("Elemento [" + i + "]: ");
                        while (!scanner.hasNextInt()) {
                            System.out.print("Valor inválido, digite un entero: ");
                            scanner.next();
                        }
                        arreglo[i] = scanner.nextInt();
                    }

                    minHeap.heapify(arreglo);
                    System.out.println("Se ha construido el montículo mínimo a partir del arreglo.");
                }

                case 5 -> {
                    if (minHeap.estaVacio()) {
                        System.out.println("El montículo está vacío.");
                    } else {
                        System.out.print("Contenido del montículo (arreglo interno): ");
                        minHeap.imprimirHeap();
                    }
                }

                case 6 -> System.out.println("Saliendo del programa...");

                default -> System.out.println("Opción inválida, intente de nuevo.");
            }

        } while (opcion != 6);

        scanner.close();
    }
}

