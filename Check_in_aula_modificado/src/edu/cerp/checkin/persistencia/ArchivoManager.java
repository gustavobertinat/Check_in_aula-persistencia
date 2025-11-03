package edu.cerp.checkin.persistencia;

import edu.cerp.checkin.model.Inscripcion;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ArchivoManager {
    private static final String RUTA = "data/inscripciones.csv";
    private static final DateTimeFormatter FMT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static List<Inscripcion> cargar() {
        List<Inscripcion> lista = new ArrayList<>();
        Path ruta = Paths.get(RUTA);
        if (!Files.exists(ruta)) return lista;

        try (BufferedReader br = Files.newBufferedReader(ruta)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length == 4) {
                    String nombre = partes[0];
                    String documento = partes[1];
                    String curso = partes[2];
                    LocalDateTime fecha = LocalDateTime.parse(partes[3], FMT);
                    lista.add(new Inscripcion(nombre, documento, curso, fecha));
                }
            }
        } catch (IOException e) {
            System.err.println("⚠ Error al leer el archivo: " + e.getMessage());
        }
        return lista;
    }

    public static void guardar(List<Inscripcion> inscripciones) {
        try {
            Files.createDirectories(Paths.get("data"));
            try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(RUTA))) {
                for (Inscripcion i : inscripciones) {
                    bw.write(i.getNombre() + "|" + i.getDocumento() + "|" + i.getCurso() + "|" + i.getFechaHora().format(FMT));
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("⚠ Error al guardar el archivo: " + e.getMessage());
        }
    }
}
