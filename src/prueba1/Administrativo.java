/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author Asus
 */

public class Administrativo extends Personal {

    private String jornada;
    private int diasTrabajados;

    public Administrativo(String nombre, int numHijos, int hijosMenores,
            String jornada, int diasTrabajados) {

        super(nombre, 850, numHijos, hijosMenores);

        this.jornada = jornada;
        this.diasTrabajados = diasTrabajados;
    }

    public double calcularSueldo() {

        double bonoJornada = diasTrabajados * 3.5;

        return getSueldoBase()
                + bonoJornada
                + calcularBonificacionHijos();
    }
}
