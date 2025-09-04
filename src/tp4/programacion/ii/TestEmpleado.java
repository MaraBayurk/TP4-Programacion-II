/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4.programacion.ii;

/**
 *
 * @author marabayurk
 */

public class TestEmpleado {
    public static void main(String[] args) {
        Empleado e1 = new Empleado("Mara", "Desarrollador");
        Empleado e2 = new Empleado("Ernesto", "Scrum Master");
        Empleado e3 = new Empleado(100, "Valentina", "Gerente", 120000);
        Empleado e4 = new Empleado("Alberto", "Desarrollador");

        e1.actualizarSalario(15);
        e2.actualizarSalario(6000);

        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);

        System.out.println("Total empleados: " + Empleado.mostrarTotalEmpleados());
    }
}
