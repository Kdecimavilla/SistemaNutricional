import java.util.ArrayList;
import java.util.Scanner;

class Ingrediente {
    String nombre;
    String tipo; // proteina, grasa, carbohidrato
    double gramos;

    public Ingrediente(String nombre, String tipo, double gramos) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.gramos = gramos;
    }
}

public class SistemaNutricional {

    static ArrayList<Ingrediente> ingredientes = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n--- SISTEMA NUTRICIONAL ---");
            System.out.println("1. Agregar ingrediente");
            System.out.println("2. Calcular valor nutricional");
            System.out.println("3. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    agregarIngrediente();
                    break;
                case 2:
                    calcularNutricion();
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 3);
    }

    public static void agregarIngrediente() {
        System.out.print("Nombre del ingrediente: ");
        String nombre = sc.nextLine();

        System.out.print("Tipo (proteina/grasa/carbohidrato): ");
        String tipo = sc.nextLine().toLowerCase();

        if (!tipo.equals("proteina") && !tipo.equals("grasa") && !tipo.equals("carbohidrato")) {
            System.out.println("Tipo inválido.");
            return;
        }

        System.out.print("Cantidad en gramos: ");
        double gramos = sc.nextDouble();
        sc.nextLine(); // limpiar buffer

        ingredientes.add(new Ingrediente(nombre, tipo, gramos));
        System.out.println("Ingrediente agregado correctamente.");
    }

    public static void calcularNutricion() {
        if (ingredientes.isEmpty()) {
            System.out.println("No hay ingredientes registrados.");
            return;
        }

        double totalCalorias = 0;
        double totalGramos = 0;

        for (Ingrediente ing : ingredientes) {
            totalGramos += ing.gramos;

            switch (ing.tipo) {
                case "proteina":
                    totalCalorias += ing.gramos * 4;
                    break;
                case "grasa":
                    totalCalorias += ing.gramos * 9;
                    break;
                case "carbohidrato":
                    totalCalorias += ing.gramos * 4;
                    break;
            }
        }

        System.out.println("\nTotal nutricional: " + totalGramos + " gramos");
        System.out.println("Calorías totales: " + totalCalorias + " kcal");

        if (totalCalorias <= 600) {
            System.out.println("Valor nutricional ACEPTABLE");
        } else {
            System.out.println("Valor nutricional NO ACEPTABLE");
        }
    }
}
