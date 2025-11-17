package EXAMEN;
public class Persona {
    private String nombre;
    private int edad;
    private float peso;
    
    public Persona(String nombre, int edad, float peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }
    
    public boolean esTarifaPreferencial() {
        return edad <= 25 || edad > 60;
    }
    
    public float calcularTarifa() {
        return esTarifaPreferencial() ? 1.5f : 3.0f;
    }
    
    public float getPeso() {
        return peso;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public String getNombre() {
        return nombre;
    }
}