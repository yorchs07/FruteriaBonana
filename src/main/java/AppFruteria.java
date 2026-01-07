
import model.Fruta;
import util.FrutaFileUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppFruteria {

    private static List<Fruta> inventario = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            opcion = leerInt("Elige una opción: ");

            switch (opcion) {
                case 1 -> añadirFruta();
                case 2 -> listarFrutas();
                case 3 -> exportar();
                case 4 -> importar();
                case 5 -> System.out.println("👋 Saliendo del programa...");
                default -> System.out.println("❌ Opción no válida");
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== FRUTERÍA ===");
        System.out.println("1. Añadir fruta");
        System.out.println("2. Listar frutas");
        System.out.println("3. Exportar a TXT");
        System.out.println("4. Importar desde TXT");
        System.out.println("5. Salir");
    }

    private static void añadirFruta() {
        int id = leerInt("ID: ");

        String nombre;
        do {
            System.out.print("Nombre: ");
            nombre = sc.nextLine().trim();
        } while (nombre.length() < 2);

        double precio;
        do {
            precio = leerDouble("Precio €/kg: ");
        } while (precio < 0);

        int stock;
        do {
            stock = leerInt("Stock kg: ");
        } while (stock < 0);

        inventario.add(new Fruta(id, nombre, precio, stock));
        System.out.println("✅ Fruta añadida correctamente");
    }

    private static void listarFrutas() {
        if (inventario.isEmpty()) {
            System.out.println("⚠️ No hay frutas en el inventario");
            return;
        }
        inventario.forEach(System.out::println);
    }

    private static void exportar() {
        try {
            FrutaFileUtil.exportar(inventario);
            System.out.println("✅ Inventario exportado a data/frutas.txt");
        } catch (IOException e) {
            System.out.println("❌ Error al exportar: " + e.getMessage());
        }
    }

    private static void importar() {
        try {
            inventario = FrutaFileUtil.importar();
            System.out.println("✅ Inventario cargado desde data/frutas.txt");
        } catch (IOException e) {
            System.out.println("❌ Error al importar: " + e.getMessage());
        }
    }

    // Métodos auxiliares seguros
    private static int leerInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Introduce un número válido");
            }
        }
    }

    private static double leerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Introduce un número válido");
            }
        }
    }
}
