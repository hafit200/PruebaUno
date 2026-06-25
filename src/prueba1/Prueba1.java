/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba1;

import javax.swing.JOptionPane;

/**
 *
 * @author Asus
 */
public class Prueba1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String nombre = JOptionPane.showInputDialog("Ingrese el nombre");

        String tipoTrabajo = JOptionPane.showInputDialog(
                "Tipo de trabajo (Campo/Oficina)");

        int diasTrabajados = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese los días trabajados"));

        int edadHijo = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese la edad del hijo"));

        Operativo op = new Operativo(
                nombre,
                920,
                tipoTrabajo,
                diasTrabajados,
                edadHijo);

        double sueldoFinal = op.calcularSueldoFinal();

        JOptionPane.showMessageDialog(null,
                "Empleado: " + nombre
                + "\nSueldo Base: $920"
                + "\nSueldo Final: $" + sueldoFinal);
    }
    }
    

