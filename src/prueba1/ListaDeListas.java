/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author Asus
 */
import java.util.ArrayList;

public class ListaDeListas {

    public static void main(String[] args) {

        // COMPROBACIÓN 1
        Personal[] listaPersonal = new Personal[2];

        listaPersonal[0] =
                new Administrativo("Carlos", 2, 1,
                        "Matutina", 30);

        listaPersonal[1] =
                new Operativo("Juan", 3, 2,
                        "Campo", 30);

        System.out.println("Administrativo y Operativo almacenados en Personal[]");

        // COMPROBACIÓN 2
        Carro[] listaCarro = new Carro[2];

        listaCarro[0] = new Carro("Toyota", 4);

        Vehiculo vehiculo = new Vehiculo("Chevrolet");

        // listaCarro[1] = vehiculo;
        // ERROR: Vehiculo no puede almacenarse en Carro[]

        System.out.println("Vehiculo NO puede almacenarse en Carro[]");

        // LISTA DE LISTAS
        Personal[][] listaDeListas = new Personal[2][2];

        listaDeListas[0][0] =
                new Administrativo("Ana", 1, 1,
                        "Vespertina", 30);

        listaDeListas[1][0] =
                new Operativo("Luis", 2, 1,
                        "Campo", 30);

        System.out.println("Lista de listas creada correctamente.");
    }
}
