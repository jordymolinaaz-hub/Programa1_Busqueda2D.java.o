import java.util.Arrays;

public class Programa2_Ordenacion2D {

    // Método para imprimir una matriz en consola
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            System.out.println(Arrays.toString(fila));
        }
    }

    // Método que ordena una fila específica con Arrays.sort
    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]); // Ordena en orden ascendente
        } else {
            System.out.println("Fila no válida.");
        }
    }

    public static void main(String[] args) {
        // Declarar matriz 3x3
        int[][] matriz = {
            {9, 2, 7},
            {4, 8, 3},
            {6, 1, 5}
        };

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        int filaAOrdenar = 1; // Ejemplo: ordenar la fila 1 (segunda fila)
        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }
}
