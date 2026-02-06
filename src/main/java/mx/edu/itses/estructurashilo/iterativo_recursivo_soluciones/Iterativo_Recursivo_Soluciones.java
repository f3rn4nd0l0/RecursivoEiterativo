/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.estructurashilo.iterativo_recursivo_soluciones;

/**
 *
 * @author ferlo
 */
public class Iterativo_Recursivo_Soluciones {

    public static void main(String[] args) {
        
        int[] myList = {1, 2, 3, 4};
        int resultado = Ejercicios.SumaArrayRecursiva(myList, 0);
        
        
        System.out.println("Ejercicio 1: ");
        System.out.println("Solucion de manera iterativa: " + Ejercicios.Ejercicio1Ite(1024));
        System.out.println("Solucion de manera recursiva: " + Ejercicios.DigitosRecursivos(1024));
        
        
        
        System.out.println("Ejercicio 2");
        System.out.println("Solucion de manera iterativa: " + Ejercicios.SumaArrayIteracion(myList));
        System.out.println("Solucion de manera recursiva: " + resultado);
        
        System.out.println("Ejercicio 3: ");
        System.out.println("Solucion de manera iterativa: " + Ejercicios.MultiplicacionIteracion(3, 4));
        System.out.println("Solucion de manera recursiva: " + Ejercicios.MultiplicacionRecursiva(3, 4));
    }
}
