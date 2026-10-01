public class Persona implements Nombrable{
    private String nombre;
    private int edad;
    private int fechaNacimiento;

    public String getNombre() {
        return this.nombre;
    }

    public Persona(String nombre, int edad, int fechaNacimiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
    }
}
