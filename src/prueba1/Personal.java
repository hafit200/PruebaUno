/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author Asus
 */




    /**
     *
     */
    public class Personal {

    private String nombre;
    private double sueldoBase;
    private int numHijos;
    private int hijosMenores;

    public Personal(String nombre, double sueldoBase, int numHijos, int hijosMenores) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
        this.numHijos = numHijos;
        this.hijosMenores = hijosMenores;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public int getNumHijos() {
        return numHijos;
    }

    public int getHijosMenores() {
        return hijosMenores;
    }

    public double calcularBonificacionHijos() {
        return (numHijos * 20) + (hijosMenores * 15);
    }
}

