package vetcare;

public class Main {
    public static void main(String[] args) {

        // Instanciamos los objetos
        Perro perro = new Perro("Max", 5, "Carlos", "Labrador", "POL-PER-001");
        Gato gato = new Gato("Luna", 3, "Ana", true, "POL-GAT-001");
        Ave ave = new Ave("Piolín", 1, "Luis", 50.5);
        Conejo conejo = new Conejo("Tambor", 2, "Sofía"); // Punto 4: Nueva especie

        Clinica clinica = new Clinica("VetCare Central", "Calle Principal 123");

        // ==========================================
        // 1. Fichas con referencia polimórfica (Puntos 1 y 4)
        // ==========================================
        System.out.println("=== 1. Fichas con referencia polimorfica ===");


        Animal[] animales = { perro, gato, ave, conejo };

        for (Animal animal : animales) {
            animal.imprimirFicha();
        }

        // ==========================================
        // 2. Vacunar los que aplican (Punto 2)
        // ==========================================
        System.out.println("\n=== 2. Vacunar los que aplican ===");

        perro.registrarVacuna("Rabia");
        perro.registrarVacuna("Parvovirus");
        gato.registrarVacuna("Leucemia Felina");

        System.out.println("El perro lleva " + perro.getVacunasAplicadas() + " vacunas aplicadas.");
        System.out.println("El gato lleva " + gato.getVacunasAplicadas() + " vacunas aplicadas.");

        // ==========================================
        // 3. Calcular las pólizas (Punto 3)
        // ==========================================
        System.out.println("\n=== 3. Calcular las pólizas ===");


        Asegurable[] asegurables = { perro, gato, clinica };

        for (Asegurable elemento : asegurables) {
            System.out.println("Póliza: " + elemento.obtenerNumeroPoliza() +
                    " | Prima Anual: $" + elemento.calcularPrimaSeguro());
        }
    }
}