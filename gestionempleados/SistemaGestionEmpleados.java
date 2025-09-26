package gestionempleados;

public class SistemaGestionEmpleados {

    public static void main(String[] args) {

        System.out.println("--- Sistema de Gestión de Empleados ---");
        
        Empleado emp1 = new Empleado("Ana Soto", "Técnico IT"); 
        Empleado emp2 = new Empleado(102, "Juan Pérez", "Gerente", 85000.00); 
        Empleado emp3 = new Empleado("Carla Díaz", "Asistente"); 
        
        System.out.println("\n--- Estado Inicial ---");
        System.out.println(emp1); 
        System.out.println(emp2);
        System.out.println(emp3); 
        
        System.out.println("\n--- Aplicando Aumentos de Salario ---");

        emp1.actualizarSalario(15.0); 
        emp2.actualizarSalario(10000); 
        
        System.out.println("\n--- Estado Final (Actualizado) ---");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        
        System.out.println("\n--- Conteo de Empleados ---");

        System.out.println("Total de empleados en el sistema: " + Empleado.mostrarTotalEmpleados());
    }
}