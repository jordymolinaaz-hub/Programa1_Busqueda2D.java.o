
package programa1_busqueda2d.java.o;

/**
 *
 * @author Jordy Molina
 */
public class Programa1_Busqueda2DJavaO {
        // Método que busca un número en la matriz
    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                if (matriz[fila][columna] == valor) {
                    return new int[]{fila, columna}; // Devuelve posición
                }
            }
        }
        return new int[]{-1, -1}; // Si no se encuentra
    }

  
    public static void main(String[] args) {
         int[][] matriz = {
            {5, 8, 12},
            {7, 3, 9},
            {13, 6, 1}
        };

        int valorBuscado = 3; // Valor a buscar
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] != -1) {
            System.out.println("El valor " + valorBuscado +
                               " se encontro en la posicion ["
                               + posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("El valor " + valorBuscado + " no se encontro en la matriz.");
        }
    }
    
}
