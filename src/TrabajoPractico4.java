/*
 * =====================================================================
 * TECNICATURA UNIVERSITARIA EN PROGRAMACIÓN A DISTANCIA
 * PROGRAMACIÓN II - TRABAJO PRÁCTICO 4
 * 
 * Tema: POO
 * Sistema de Gestión de Empleados
 * 
 * Estudiante: Lautaro Ariel Cejas
 * =====================================================================
 */

// Clase Empleado con todos los conceptos de POO aplicados
class Empleado {
    // Atributos privados (Encapsulamiento)
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    // Atributo estático para contar empleados creados
    private static int totalEmpleados = 0;
    
    // Constructor completo - recibe todos los parámetros
    public Empleado(int id, String nombre, String puesto, double salario) {
        // Uso de 'this' para referenciar los atributos de la instancia
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        
        // Incrementar contador estático
        totalEmpleados++;
    }
    
    // Constructor que solo recibe nombre y puesto (sobrecarga)
    public Empleado(String nombre, String puesto) {
        // Uso de 'this' para distinguir parámetros de atributos
        this.nombre = nombre;
        this.puesto = puesto;
        
        // Asignar valores por defecto
        this.id = totalEmpleados + 1; // ID automático
        this.salario = 50000.0; // Salario por defecto
        
        // Incrementar contador estático
        totalEmpleados++;
    }
    
    // Métodos sobrecargados para actualizar salario
    
    // Actualizar salario por porcentaje
    public void actualizarSalario(double porcentaje) {
        if (porcentaje > 0) {
            this.salario = this.salario + (this.salario * porcentaje / 100);
        } else {
            System.out.println("El porcentaje debe ser positivo");
        }
    }
    
    // Actualizar salario por cantidad fija
    public void actualizarSalario(int cantidadFija) {
        if (cantidadFija > 0) {
            this.salario = this.salario + cantidadFija;
        } else {
            System.out.println("La cantidad debe ser positiva");
        }
    }
    
    // Método toString() para representación legible del objeto
    @Override
    public String toString() {
        return String.format("Empleado [ID: %d, Nombre: %s, Puesto: %s, Salario: $%.2f]", 
                           id, nombre, puesto, salario);
    }
    
    // Método estático para mostrar total de empleados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
    
    // Getters y Setters (Encapsulamiento)
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            System.out.println("El nombre no puede estar vacío");
        }
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        if (puesto != null && !puesto.trim().isEmpty()) {
            this.puesto = puesto;
        } else {
            System.out.println("El puesto no puede estar vacío");
        }
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            System.out.println("El salario no puede ser negativo");
        }
    }
}

// Clase de prueba para demostrar el funcionamiento
public class TestEmpleados {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN DE EMPLEADOS ===\n");
        
        // Crear empleados usando el constructor completo
        System.out.println("1. Creando empleados con constructor completo:");
        Empleado emp1 = new Empleado(101, "Ana García", "Desarrolladora Senior", 80000.0);
        Empleado emp2 = new Empleado(102, "Carlos López", "Analista de Sistemas", 65000.0);
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println("Total empleados después de crear 2: " + Empleado.mostrarTotalEmpleados());
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Crear empleados usando el constructor simplificado
        System.out.println("2. Creando empleados con constructor simplificado:");
        Empleado emp3 = new Empleado("María Rodríguez", "Diseñadora UX");
        Empleado emp4 = new Empleado("Pedro Martínez", "Tester QA");
        
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println("Total empleados después de crear 4: " + Empleado.mostrarTotalEmpleados());
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Aplicar aumentos de salario usando métodos sobrecargados
        System.out.println("3. Aplicando aumentos de salario:");
        
        // Aumento por porcentaje
        System.out.println("\nAntes del aumento por porcentaje:");
        System.out.println(emp1);
        emp1.actualizarSalario(10.0); // 10% de aumento
        System.out.println("Después del aumento del 10%:");
        System.out.println(emp1);
        
        // Aumento por cantidad fija
        System.out.println("\nAntes del aumento por cantidad fija:");
        System.out.println(emp3);
        emp3.actualizarSalario(5000); // $5000 de aumento
        System.out.println("Después del aumento de $5000:");
        System.out.println(emp3);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Demostrar encapsulamiento usando getters y setters
        System.out.println("4. Demostrando encapsulamiento con getters y setters:");
        
        System.out.println("Información actual de emp2:");
        System.out.println("ID: " + emp2.getId());
        System.out.println("Nombre: " + emp2.getNombre());
        System.out.println("Puesto: " + emp2.getPuesto());
        System.out.println("Salario: $" + emp2.getSalario());
        
        // Modificar usando setters
        emp2.setPuesto("Arquitecto de Software");
        emp2.setSalario(75000.0);
        
        System.out.println("\nDespués de modificar puesto y salario:");
        System.out.println(emp2);
        
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Mostrar todos los empleados y total final
        System.out.println("5. Resumen final de todos los empleados:");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println(emp4);
        
        System.out.println("\n📊 ESTADÍSTICAS FINALES:");
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
        
        // Demostrar validaciones de los setters
        System.out.println("\n" + "=".repeat(50) + "\n");
        System.out.println("6. Demostrando validaciones:");
        
        System.out.println("Intentando establecer nombre vacío:");
        emp1.setNombre("");
        
        System.out.println("Intentando establecer salario negativo:");
        emp1.setSalario(-1000);
        
        System.out.println("Intentando aumento con porcentaje negativo:");
        emp1.actualizarSalario(-5.0);
        
        System.out.println("\n¡Sistema de gestión de empleados funcionando correctamente!");
    }
}