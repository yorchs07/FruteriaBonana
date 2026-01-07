package util;

import model.Fruta;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FrutaFileUtil {

    private static final String RUTA = "data/frutas.txt";

    // Exportar
    public static void exportar(List<Fruta> frutas) throws IOException {
        File file = new File(RUTA);
        file.getParentFile().mkdirs();

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {

            for (Fruta f : frutas) {
                bw.write(f.toTxtLine());
                bw.newLine();
            }
        }
    }

    // Importar
    public static List<Fruta> importar() throws IOException {
        List<Fruta> frutas = new ArrayList<>();
        File file = new File(RUTA);

        if (!file.exists()) {
            throw new FileNotFoundException("No existe el archivo frutas.txt");
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 4) {
                    int id = Integer.parseInt(partes[0]);
                    String nombre = partes[1];
                    double precio = Double.parseDouble(partes[2]);
                    int stock = Integer.parseInt(partes[3]);

                    frutas.add(new Fruta(id, nombre, precio, stock));
                }
            }
        }
        return frutas;
    }

}
