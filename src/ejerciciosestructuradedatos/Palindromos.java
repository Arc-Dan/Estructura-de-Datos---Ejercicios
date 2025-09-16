/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciosestructuradedatos;

import java.util.Scanner;

/**
 *
 * @author dag13
 */
public class Palindromos {
    public static void main(String[] args) {
        
        //Se imprime instrucción al usuario y se crea nueva instancia en la clase "Scanner"
        System.out.println("El programa detecta si el texto ingresado es un palíndromo.");
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngrese un texto: ");
        
        try{
            //Se almacena texto ingresado por el usuario y se declaran variables vacías
            String texto = scanner.nextLine();
            String textoOriginal = "";
            String textoVolteado = "";
        
            //Ciclo "for each" para iterar cada letra de la palabra ingresada por el usuario
            for (char l : texto.toCharArray()){
                //Si el caracter actual es un ESPACIO, se salta la iteración y continúa con la siguiente
                if(String.valueOf(l).equals(" ")){
                    continue;
                } else {
                    //Variable "textoOriginal" concatena caracteres de "texto" sin espacios
                    //Variable "textoVolteado" concatena caracteres de "texto" al revés y sin espacios
                    textoOriginal += l;
                    textoVolteado = l + textoVolteado;
                }
                
            }
            //Se compara si el texto original sin espacios es equivalente al texto volteado sin espacios
            if(String.valueOf(textoVolteado.toLowerCase()).equals(textoOriginal.toLowerCase())){
                System.out.println("\nEl texto: \"" + texto + "\" es un palíndromo.\n");
            } else { System.err.println("\nEl texto: \"" + texto + "\" NO es un palíndromo.\n"); }
            
        } catch(Exception e){ System.err.println("Ha ocurrido un error. Por favor, vuelva a intentarlo.");}
    }
}
