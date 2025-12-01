/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tables;

/**
 *
 * @author Mouhamed Diop !!!
 */
public class Tables {
    public static void main(String[] args) {

        // Boucle pour chaque table (1 jusqu'à 12)
        for (int nombre = 1; nombre <= 12; nombre++) {

            System.out.println("\n--- Table de " + nombre + " ---");

            // Boucle pour multiplier le nombre de 1 à 12
            for (int i = 1; i <= 12; i++) {
                System.out.println(nombre + " x " + i + " = " + (nombre * i));
            }
        }
    }
}
