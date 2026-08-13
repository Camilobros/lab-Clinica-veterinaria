package vetcare;

import java.util.ArrayList;
import java.util.List;

public class Gato extends Animal implements Vacunable, Asegurable {
    private boolean esEsterilizado;
    private List<String> vacunas;
    private String numeroPoliza;


    public Gato(String nombre, int edad, String nombreDueno, boolean esEsterilizado, String numeroPoliza) {
        super(nombre, edad, nombreDueno);
        this.esEsterilizado = esEsterilizado;
        this.numeroPoliza = numeroPoliza;
        this.vacunas = new ArrayList<>();
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000;
    }


    @Override
    public void registrarVacuna(String nombre) {
        this.vacunas.add(nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return this.vacunas.size();
    }


    @Override
    public double calcularPrimaSeguro() {
        // Operador ternario: si es esterilizado 120k, si no 200k
        return esEsterilizado ? 120000 : 200000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return this.numeroPoliza;
    }
}