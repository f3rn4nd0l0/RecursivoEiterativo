/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.estructurashilo.iterativo_recursivo_soluciones;

/**
 *
 * @author ferlo
 */
public class Ejercicios {
    
    public static int Ejercicio1Ite(int x){
 int cont = 0;
        if (x==0) return 1;
        while (x>0) {
            cont++;
            x=(x/10);
        }
        return cont;
    }
    
    public static int DigitosRecursivos(int x){
        if (x<10) return 1;
        return 1 + DigitosRecursivos(x / 10);        
    }
    
    
    public static int SumaArrayIteracion(int[] arreglo){
        int sumaArre = 0;
        for (int i = 0; i < arreglo.length; i++) {
            sumaArre += arreglo[i];
        }
        return sumaArre;
    }
    
    public static int SumaArrayRecursiva(int array[], int indice){
        if (indice == array.length) {
            return 0;
        }
        
        return array[indice] + SumaArrayRecursiva(array, indice + 1);
    }
    
    
    public static int MultiplicacionIteracion(int x, int n){
        if(x==1){
            return x;
        }
        int total = 0;
        for (int i = 0; i < n; i++) {
            total = total + x;
        }
        return total;
    }
    
    public static int MultiplicacionRecursiva(int x, int n){
        if(n == 0){
           return 0; 
        }
        
        if(n == 1){
            return x;
        }
        return n + MultiplicacionRecursiva(x,n-1);
                
    }
    
    
    
    
    
    
    
}
