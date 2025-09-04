/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4.programacion.ii;

/**
 *
 * @author marabayurk
 */
public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados;
    
    // Constructor que recibe todos los atributos como parámetros
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
     // Constructor que recibe solo nombre y puesto, asignando un id automático y un salario por defecto.
    public Empleado(String nombre, String puesto) {
        this.id = totalEmpleados + 1;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 50000;
        totalEmpleados++;
    }
    
    // Métodos sobrecargado para actualizar salario
    public void actualizarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100);
    }

    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
    }
        
    // Método estatico para retornar el total de empleados creados hasta el momento
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
    
    // Método toString()
    @Override
    public String toString() {
        return "Empleado [ID=" + id + 
               ", Nombre=" + nombre + 
               ", Puesto=" + puesto + 
               ", Salario=$" + salario + "]";
    }

}


