package EXAMEN;
import java.util.ArrayList;
import java.util.List;

public class Linea {
    private String color;
    private List<Persona> filaPersonas;
    private List<Cabina> cabinas;
    private int cantidadCabinas;
    
    public Linea(String color) {
        this.color = color;
        this.filaPersonas = new ArrayList<>();
        this.cabinas = new ArrayList<>();
        this.cantidadCabinas = 0;
    }
    
    public void agregarPersona(Persona p) {
        filaPersonas.add(p);
    }
    
    public void agregarCabina(Cabina cab) {
        cabinas.add(cab);
        cantidadCabinas++;
    }
    
    public boolean verificarReglasLinea() {
        for (Cabina cabina : cabinas) {
            if (!cabina.verificarReglasCabina()) {
                return false;
            }
        }
        return true;
    }
    
    public float calcularIngresoLinea() {
        float ingresoTotal = 0;
        for (Cabina cabina : cabinas) {
            ingresoTotal += cabina.calcularIngresoCabina();
        }
        return ingresoTotal;
    }
    
    public float calcularIngresoRegular() {
        float ingresoTotal = 0;
        for (Cabina cabina : cabinas) {
            ingresoTotal += cabina.calcularIngresoRegular();
        }
        return ingresoTotal;
    }
    
    public String getColor() {
        return color;
    }
    
    public List<Cabina> getCabinas() {
        return cabinas;
    }
    
    public List<Persona> getFilaPersonas() {
        return filaPersonas;
    }
}