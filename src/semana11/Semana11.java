/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana11;

/**
 *
 * @author hp
 */
import java.util.Scanner;
public class Semana11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         int f = 5;
        int c = 5;
 Scanner scanner = new Scanner(System.in);

        int[][] M = new int[f][c];
         System.out.print( "Ingresa valores para una m 5x5: \n ");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
              System.out.print("Ingresa valores para la posicion [" + i + "][" + j + "]: ");  
                M[i][j] = scanner.nextInt();
            }
        }
              System.out.println("\nMatriz ingresada:\n");
        
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(M[i][j] + " ");
            }
            System.out.println();
        
        
        }
        scanner.close();
    }
    
}
