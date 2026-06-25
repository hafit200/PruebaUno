/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author Asus
 */
public class Operativo extends Personal {

    private String tipoTrabajo;
    private int diasTrabajados;

    public Operativo(String nombre, int numHijos, String tipoTrabajo, int hijosMenores, int diasTrabajados) {

        super(nombre, 920, numHijos, hijosMenores);
        this.tipoTrabajo = tipoTrabajo;
        this.diasTrabajados = diasTrabajados;
    }

    public double calcularSueldo() {

        double bonoTrabajo = 0;

        if (tipoTrabajo.equalsIgnoreCase("campo")) {
            bonoTrabajo = diasTrabajados * 10;
        } else {
            bonoTrabajo = diasTrabajados * 5;
        }

        return getSueldoBase()
                + bonoTrabajo
                + calcularBonificacionHijos();
    }

    public String getTipoTrabajo() {
        return tipoTrabajo;
    }

    public void setTipoTrabajo(String tipoTrabajo) {
        this.tipoTrabajo = tipoTrabajo;
    }

    public int getDiasTrabajados() {
        return diasTrabajados;
    }

    public void setDiasTrabajados(int diasTrabajados) {
        this.diasTrabajados = diasTrabajados;
    }
}
