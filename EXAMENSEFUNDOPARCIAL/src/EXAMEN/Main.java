package EXAMEN;

public class Main {
    public static void main(String[] args) {
        MiTeleferico teleferico = new MiTeleferico();
        
        Linea lineaAmarilla = new Linea("Amarillo");
        Linea lineaRoja = new Linea("Rojo");
        Linea lineaVerde = new Linea("Verde");
        
        teleferico.agregarLinea(lineaAmarilla);
        teleferico.agregarLinea(lineaRoja);
        teleferico.agregarLinea(lineaVerde);
        
        teleferico.agregarCabina("Amarillo");
        teleferico.agregarCabina("Amarillo");
        teleferico.agregarCabina("Rojo");
        teleferico.agregarCabina("Verde");
        
        Persona persona1 = new Persona("Juan", 30, 70.5f);
        Persona persona2 = new Persona("Maria", 20, 55.0f);
        Persona persona3 = new Persona("Carlos", 65, 80.0f);
        Persona persona4 = new Persona("Ana", 40, 60.0f);
        Persona persona5 = new Persona("Luis", 15, 45.0f);
        
        System.out.println("=== INCISO A ===");
        boolean agregado1 = teleferico.agregarPrimeraPersonaCabina(1, persona1, "Amarillo");
        System.out.println("Persona 1 (Regular) agregada a cabina 1 Amarillo: " + agregado1);
        
        boolean agregado2 = teleferico.agregarPrimeraPersonaCabina(2, persona3, "Amarillo");
        System.out.println("Persona 3 (Preferencial) agregada a cabina 2 Amarillo: " + agregado2);
        
        boolean agregado3 = teleferico.agregarPrimeraPersonaCabina(1, persona4, "Rojo");
        System.out.println("Persona 4 (Regular) agregada a cabina 1 Rojo: " + agregado3);
        
        teleferico.agregarPersonaFila(persona2, "Amarillo");
        teleferico.agregarPersonaFila(persona5, "Verde");
        
        System.out.println("\n=== INCISO B ===");
        boolean reglasCumplidas = teleferico.verificarReglasCabinas();
        System.out.println("Todas las cabinas cumplen las reglas: " + reglasCumplidas);
        
        System.out.println("\n=== INCISO C ===");
        float ingresoTotal = teleferico.calcularIngresoTotal();
        System.out.println("Ingreso total de todas las líneas: " + ingresoTotal + " bs");
        
        System.out.println("\n=== INCISO D ===");
        String lineaMaxIngreso = teleferico.lineaConMasIngresoRegular();
        System.out.println("Línea con más ingreso solo con tarifa regular: " + lineaMaxIngreso);
        
        System.out.println("\n=== DETALLES POR LÍNEA ===");
        for(Linea linea : teleferico.getLineas()) {
            System.out.println("Línea " + linea.getColor() + 
                " - Ingreso total: " + linea.calcularIngresoLinea() + 
                " bs, Ingreso regular: " + linea.calcularIngresoRegular() + " bs");
        }
    }
}
