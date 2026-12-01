package org.example.grafos;

public class GrafoMatriz {

    public static void main(String[] args) {

        String[] nombres = {"A", "B", "C", "D"};
        int[][] grafo = new int[4][4];
        // A
        grafo[0][1] = 1;
        grafo[0][2] = 1;
        // B
        grafo[1][0] = 1;
        grafo[1][2] = 1;
        grafo[1][3] = 1;
        // C
        grafo[2][0] = 1;
        grafo[2][1] = 1;
        // D
        grafo[3][1] = 1;

        System.out.println("IMPRIMIR");
        // nombres
        System.out.print("  ");
        for (int f = 0; f < nombres.length; f++) {
            System.out.print(nombres[f] + " ");
        }
        System.out.println("");
        for (int f = 0; f < grafo.length; f++) {
            // columnas
            System.out.print(nombres[f] + " ");
            for (int c = 0; c < grafo[f].length; c++) {
                System.out.print(grafo[f][c] + " ");
            }
            System.out.println("");
        }



    }
}
