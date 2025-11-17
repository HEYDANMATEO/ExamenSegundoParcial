package EXAMEN;

import java.util.ArrayList;
import java.util.List;

public class MiTeleferico {
    private List<Linea> lineas;
    private float cantidadIngresos;
    
    public MiTeleferico() {
        this.lineas = new ArrayList<>();
        this.cantidadIngresos = 0;
    }
    
    public void agregarPersonaFila(Persona p, String lineaColor) {
        for (Linea linea : lineas) {
            if (linea.getColor().equals(lineaColor)) {
                linea.agregarPersona(p);
                return;
            }
        }
    }
    
    public void agregarCabina(String lineaColor) {
        for (Linea linea : lineas) {
            if (linea.getColor().equals(lineaColor)) {
                Cabina nuevaCabina = new Cabina(linea.getCabinas().size() + 1);
                linea.agregarCabina(nuevaCabina);
                return;
            }
        }
    }
    
    public void agregarLinea(Linea linea) {
        lineas.add(linea);
    }
    
    public boolean agregarPrimeraPersonaCabina(int nroCabina, Persona p, String lineaColor) {
        for (Linea linea : lineas) {
            if (linea.getColor().equals(lineaColor)) {
                for (Cabina cabina : linea.getCabinas()) {
                    if (cabina.getNroCabina() == nroCabina) {
                        return cabina.agregarPrimeraPersona(p);
                    }
                }
            }
        }
        return false;
    }
    
    public boolean verificarReglasCabinas() {
        for (Linea linea : lineas) {
            if (!linea.verificarReglasLinea()) {
                return false;
            }
        }
        return true;
    }
    
    public float calcularIngresoTotal() {
        float ingresoTotal = 0;
        for (Linea linea : lineas) {
            ingresoTotal += linea.calcularIngresoLinea();
        }
        cantidadIngresos = ingresoTotal;
        return ingresoTotal;
    }
    
    public String lineaConMasIngresoRegular() {
        Linea lineaMax = null;
        float maxIngreso = -1;
        
        for (Linea linea : lineas) {
            float ingresoRegular = linea.calcularIngresoRegular();
            if (ingresoRegular > maxIngreso) {
                maxIngreso = ingresoRegular;
                lineaMax = linea;
            }
        }
        
        return lineaMax != null ? lineaMax.getColor() : "No hay líneas";
    }
    
    public List<Linea> getLineas() {
        return lineas;
    }
    
    public float getCantidadIngresos() {
        return cantidadIngresos;
    }
}