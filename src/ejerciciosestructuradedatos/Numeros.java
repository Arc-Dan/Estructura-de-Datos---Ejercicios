/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosestructuradedatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
/**
 *
 * @author dag13
 */
public class Numeros {

    /**
     * Calcula si un determinado número es un número primo.
     * @param numero Valor numérico Float al que se calculará si es primo o no.
     * @param numerosPrimos Lista String donde se almacenarán los números que sean primos.
     * @return Retorna un tipo boolean; false si no es primo, o true, si el primo.
     */
    public static boolean calcularPrimos(Float numero, List<String> numerosPrimos) {
        //Si el número es menor a dos, no es primo
        if (numero < 2) {
            return false;
        }
        //Se itera y se calcula el módulo del número actual, hasta el valor de su raíz cuadrada -
        //para saber si el primo. Si el residuo de la división con otro número es 0, no es primo
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        numerosPrimos.add(numero.toString());
        return true;
    }
    
    public static void main(String[] args) {
        //Se crea una nueva instancia en la clase Random:
        Random random = new Random();
        
        //Declaración de variables:
        float[] numeros = new float[10];
        int contador = 1;
        Float contadorPrimo = 0f;
        float suma = 0;
        List<String> numerosPrimos = new ArrayList<>();
        List<String> numerosPares = new ArrayList<>();
        float minimo = 1; //El rango de números aleatorios es de 1 a 100
        float maximo = 0;
        
        //Ciclo "for" para agregar los números random a la lista "numeros"
        for (int i = 0; i <= numeros.length-1; i++){
            int numeroRandom = random.nextInt(100) + 1;
            numeros[i] = numeroRandom;
            }
        
        //Se imprimen los elementos de la lista enumerados y entre comillas
        System.out.println("\nLos números de la lista son:");
        for (Float n : numeros){
            calcularPrimos(n, numerosPrimos);
            if(n%2 == 0){
                numerosPares.add(n.toString());
            }
            System.out.println(contador + ".- \"" + n.intValue() + "\"");
            //Se acumula la suma de los números
            suma += n;
            contador++;
        }
        
        //Se imprime el promedio, calculado en la concatenación
        System.out.println("\nEl promedio es: "+suma+"/"+numeros.length+" = "+suma/numeros.length);
        
        //Se evalúa si la lista de números primos está vacía, si no lo está, imprime los numeros primos enumerados
        if(numerosPrimos.size() < 1){
            System.out.println("\nNo hay números primos en la lista.");
        } else{
            System.out.println("\nLos números primos son:");
            contador = 1;
            for (int i = 0; i < numerosPrimos.size(); i++){
                System.out.println(contador + ".- \"" + numerosPrimos.get(i) + "\"");
                contador++;
            }
        }
        
        //Se evalúa si la lista de números pares está vacía, si no lo está, imprime los numeros pares enumerados
        if(numerosPares.size() < 1){
            System.out.println("\nNo hay números pares en la lista.");
        } else{
            System.out.println("\nLos números paress son:");
            contador = 1;
            for (int i = 0; i < numerosPares.size(); i++){
                System.out.println(contador + ".- \"" + numerosPares.get(i) + "\"");
                contador++;
            }
        }
        
        //Se asigna el valor del primer elemento del Array a la variable "mínimo"
        minimo = numeros[0];
        //Se calculan los valores mínimos y máximos y se imprimen en consola
        for(float n : numeros){
            if(n < minimo){
                minimo = n;
            }
            if(n > maximo){
                maximo = n;
            }
        }
        System.out.println("\nEl valor mínimo es: "+(int)minimo+"\nEl valor máximo es: "+(int)maximo);
    }
}