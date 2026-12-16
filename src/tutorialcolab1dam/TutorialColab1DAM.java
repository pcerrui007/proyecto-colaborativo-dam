/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tutorialcolab1dam;

/**
 *
 * @author localuser-equipo
 */
public class TutorialColab1DAM {

    public static void main(String[] args) {
        
        PersonaJuanPedro persona = new PersonaJuanPedro("Juan Pedro Garcia Perez", 25, "Granada");

        System.out.println("Codigo completado por " + persona.getNombre()
                + " - Edad: " + persona.getEdad()
                + " - Ciudad: " + persona.getCiudad());
    }
    
}
