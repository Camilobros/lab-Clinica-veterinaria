package vetcare;

import java.util.ArrayList;
import java.util.List;

public class Perro extends Animal implements Vacunable, Asegurable {
    private String raza;
    private List<String> vacunas;
    private String numeroPoliza;


    public Perro(String nombre, int edad, String nombreDueno, String raza, String numeroPoliza) {
        super(nombre, edad, nombreDueno);
        this.raza = raza;
        this.numeroPoliza = numeroPoliza;
        this.vacunas = new ArrayList<>();
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000 + (3000 * edad);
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
        return 80000 * edad;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return this.numeroPoliza;
    }
}