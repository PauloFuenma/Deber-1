package deitel13.interfaz;

import deitel13.negocio.empleado;
import javax.swing.*;

public class PruebaEmpleado {
    public static void main(String[] args) {
        String nombre, apellido;
        int salario;
        empleado e1; //referencias
        empleado e2;
        nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido: ");
        salario = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el salario: "));
        e1 = new empleado(nombre, apellido, salario);
        nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
        apellido = JOptionPane.showInputDialog("Ingrese el apellido: ");
        salario = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el salario: "));
        e2 = new empleado(nombre, apellido, salario);

        System.out.println("Salario anual antes del aumento");
        System.out.println("Empleado 1: " + e1.getNombre() + " " + e1.getApellido() + " -> $ " + (e1.getSalario() * 12));
        System.out.println("Empleado 2: " + e2.getNombre() + " " + e2.getApellido() + " -> $ " + (e2.getSalario() * 12));

        e1.setSalario((int)Math.round(e1.getSalario() * 1.10));
        e2.setSalario((int)Math.round(e2.getSalario() * 1.10));

        System.out.println("\n Salario anual despues del aumento del 10% ");
        System.out.println("Empleado 1: " + e1.getNombre() + " " + e1.getApellido() + " -> $" + (e1.getSalario() * 12));
        System.out.println("Empleado 2: " + e2.getNombre() + " " + e2.getApellido() + " -> $" + (e2.getSalario() * 12));
    }
}
