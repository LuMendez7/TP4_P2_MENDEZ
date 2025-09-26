package gestionempleados;

public class Empleado {

    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    private static int totalEmpleados = 0; 
    private static int nextId = 1; 

    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++; 
    }

    public Empleado(String nombre, String puesto) {
        this.id = nextId++; 
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 30000.00; 
        totalEmpleados++; 
    }

    public int getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getPuesto() {
        return puesto;
    }
    public double getSalario() {
        return salario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void actualizarSalario(double porcentaje) {
        if (porcentaje > 0) {
            this.salario += this.salario * (porcentaje / 100);
        }
    }

    public void actualizarSalario(int cantidadFija) {
        if (cantidadFija > 0) {
            this.salario += cantidadFija;
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Puesto: " + puesto + " | Salario: $" + String.format("%.2f", salario);
    }

    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
}