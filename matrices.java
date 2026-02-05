import java.util.Scanner;

public class matrices{

    public static void completarMatrices(int[][] matriz, Scanner sc, String nombre) {
        System.out.println("Ingrese los valores para la " + nombre + ":");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
    }

    public static int[][] sumaMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                resultado[i][j] = A[i][j] + B[i][j];
            }
        }
        return resultado;
    }

    public static int[][] restaMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                resultado[i][j] = A[i][j] - B[i][j];
            }
        }
        return resultado;
    }

    public static int[][] multiplicacionMatriz(int[][] A, int[][] B) {
        int[][] resultado = new int[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                resultado[i][j] = A[i][j] * B[i][j];
            }
        }
        return resultado;
    }

    public static void mostrarResultado(int[][] matriz, String operacion) {
        System.out.println("Resultado de la " + operacion + ":");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Función principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] matrizA = new int[2][3];
        int[][] matrizB = new int[2][3];

        completarMatrices(matrizA, sc, "Matriz A");
        completarMatrices(matrizB, sc, "Matriz B");

        int[][] suma = sumaMatriz(matrizA, matrizB);
        int[][] resta = restaMatriz(matrizA, matrizB);
        int[][] multiplicacion = multiplicacionMatriz(matrizA, matrizB);

        System.out.println("----------------------------");
        mostrarResultado(suma, "suma");
        System.out.println("----------------------------");
        mostrarResultado(resta, "resta");
        System.out.println("----------------------------");
        mostrarResultado(multiplicacion, "multiplicación");
        System.out.println("----------------------------");

        sc.close();
    }
}
