/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;

import Clases.Persona;

/**
 *
 * @author Estudiantes
 */
public class Main {

    public static void main(String[] args) {
        
        Persona p = new Persona();
        p.setCedula(123456789);
        System.out.println("el valor de la cedula es: "+p.getCedula());
        
        Persona p2 = new Persona(1234,"freider");
    }
    
}
