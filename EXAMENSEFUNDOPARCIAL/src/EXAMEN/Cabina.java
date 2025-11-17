package EXAMEN;
import java.util.ArrayList;
import java.util.List;

public class Cabina {
    private int nroCabina;
    private List<Persona> personasAbordo;
    
    public Cabina(int nroCabina) {
        this.nroCabina = nroCabina;
        this.personasAbordo = new ArrayList<>();
    }
    
    public boolean agregarPrimeraPersona(Persona p) {
        if (personasAbordo.isEmpty() && personasAbordo.size() < 10 && (calcularPesoActual() + p.getPeso()) <= 850) {
            personasAbordo.add(p);
            return true;
        }
        return false;
    }
    
    public boolean agregarPersona(Persona p) {
        if (personasAbordo.size() < 10 && (calcularPesoActual() + p.getPeso()) <= 850) {
            personasAbordo.add(p);
            return true;
        }
        return false;
    }
    
    public boolean verificarReglasCabina() {
        return personasAbordo.size() <= 10 && calcularPesoActual() <= 850;
    }
    
    public float calcularPesoActual() {
        float pesoTotal = 0;
        for (Persona p : personasAbordo) {
            pesoTotal += p.getPeso();
        }
        return pesoTotal;
    }
    
    public float calcularIngresoCabina() {
        float ingreso = 0;
        for (Persona p : personasAbordo) {
            ingreso += p.calcularTarifa();
        }
        return ingreso;
    }
    
    public float calcularIngresoRegular() {
        float ingreso = 0;
        for (Persona p : personasAbordo) {
            if (!p.esTarifaPreferencial()) {
                ingreso += 3.0f;
            }
        }
        return ingreso;
    }
    
    public List<Persona> getPersonasAbordo() {
        return personasAbordo;
    }
    
    public int getNroCabina() {
        return nroCabina;
    }
    
    public int getCantidadPersonas() {
        return personasAbordo.size();
    }
}