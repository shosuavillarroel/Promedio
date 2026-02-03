package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner mv = new Scanner(System.in);
        String name;
        double primero,segundo,promedio,tercero;
        System.out.println("---- CALCULAR PROMEDIO ---");
        System.out.println("\nIngresa tu nombre");
        name = mv.nextLine();
        System.out.println("\nIngresa la calificacion de la tarea");
        tercero = mv.nextDouble();
        System.out.println("\nIngresa la calificacion de la evuluacion ");
        primero = mv.nextDouble();
        System.out.println("\nIngresa la calificicion del proyecto ");
        segundo = mv.nextDouble();
        promedio=(primero+segundo+tercero)/3;
        if (promedio>=7){
            System.out.println("\nEl estudiante "+name+" aprueba con una calificaion de "+promedio);
        }
        else {
            System.out.println("\nEl estudiante "+name+" re" +
                    "prueba con una calificaion de "+promedio);
        }
        System.out.println();
    }
}