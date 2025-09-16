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
public class RFC {
    /**
     * Itera los caracteres del texto ingresado por el usuario un determinado número de veces según el tipo de dato requerido.
     * @param datos Son los datos ingresados por el usuario (nombre, apellidos, fecha de nacimiento, etc.).
     * @param limite Es el número de veces que se ciclará (y concatenará) según sea necesario.
     * @param RFC Es el RFC del usuario, según los datos ingresados.
     * @return El RFC concatenado por los datos del usuario.
     */
    static String iterarTexto(String datos, int limite, String RFC){
        int contador = 0;
        for (char c : datos.toCharArray()){
            if(contador < limite){
                RFC += c;
                contador++;
            } else{
                break;
            }
        }
        return RFC;
    }
    
    public static void main(String[] args){
        //Se inicializa la variable RFC con un string vacío:
        String RFC = "";
        
        //Imprime el propósito del programa y se crea una nueva instancia "scanner" en la clase "Scanner"
        System.out.println("\nEl programa genera el RFC del usuario, según los datos proporcionados");
        Scanner scanner = new Scanner(System.in);
        
        //Imprime instrucción al usuario para ingresar su apellido paterno
        System.out.print("Por favor, ingrese su apellido paterno: ");
        String apellidoPaterno = scanner.nextLine();
        //Se añaden las dos primeras letras del apellido paterno
        RFC = iterarTexto(apellidoPaterno, 2, RFC);
        
        //Imprime instrucción al usuario para ingresar su apellido materno
        System.out.print("Por favor, ingrese su apellido materno: ");
        String apellidoMaterno = scanner.nextLine();
        //Se añaden la primera letra del apellido materno
        RFC = iterarTexto(apellidoMaterno, 1, RFC);
        
        //Imprime instrucción al usuario para ingresar su primer nombre
        System.out.print("Por favor, ingrese su primer nombre: ");
        String primerNombre = scanner.nextLine();
        //Se añaden la primera letra del apellido materno y se convierte todo el "RFC" a mayúsculas
        RFC = iterarTexto(primerNombre, 1, RFC).toUpperCase();
        
        //Imprime instrucción al usuario para ingresar su año de nacimiento
        System.out.print("Por favor, ingrese su año de nacimiento. (Ej. 1985, 2002): ");
        String anioNacimiento = scanner.nextLine();
        byte cont = 0;
        for(char a : anioNacimiento.toCharArray()){
            cont++;
            if(cont > 2){
                RFC += a;
            }
        }
        //Imprime instrucción al usuario para ingresar su mes de nacimiento
        System.out.print("Por favor, ingrese su mes de nacimiento. (Ej. 02, 06, 12): ");
        String mesNacimiento = scanner.nextLine();
        RFC += mesNacimiento;
        
        //Imprime instrucción al usuario para ingresar su mes de nacimiento
        System.out.print("Por favor, ingrese su día de nacimiento. (Ej. 01, 09, 14, 28): ");
        String diaNacimiento = scanner.nextLine();
        RFC += diaNacimiento;
        
        //Imprime el RFC
        System.out.print("\nSu RFC es: " + RFC + "\n");
    }
}