/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4poo;

/**
 *
 * @author user
 */
public class Main {
    public static void main(String[] args) {
        // Crear empleados con ambos constructores
        Empleado emp1 = new Empleado(1, "Ana López", "Gerente", 55000.0);
        Empleado emp2 = new Empleado("Carlos Pérez", "Analista");
        Empleado emp3 = new Empleado("Lucía Gómez", "Desarrolladora");

        // Actualizar salarios
        emp1.actualizarSalario(10); // 10% de aumento
        emp2.actualizarSalario(5000); // Aumento fijo

        // Mostrar información de empleados
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());
        
        // Mostrar total de empleados creados
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
     }           

}
