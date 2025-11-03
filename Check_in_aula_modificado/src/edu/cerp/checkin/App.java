package edu.cerp.checkin;

import edu.cerp.checkin.console.MainConsole;
import edu.cerp.checkin.logic.SesionService;
import edu.cerp.checkin.persistencia.ArchivoManager;
import edu.cerp.checkin.ui.CheckInGUI;

public class App {
    public static void main(String[] args) {
        boolean usarGui = true;

        for (String a : args) {
            if ("--gui".equalsIgnoreCase(a)) {
                usarGui = true;
                break;
            }
        }

        SesionService service = new SesionService();

        // Cargar datos desde archivo si existen
        service.cargarDesdeArchivo();

        // Si no hay datos, cargar demo
        if (service.listar().isEmpty()) {
            service.cargarDatosDemo();
        }

        if (usarGui) {
            CheckInGUI.show(service);
        } else {
            MainConsole.run(service);
        }

        // Guardar los datos al salir
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            ArchivoManager.guardar(service.listar());
            System.out.println("✅ Datos guardados en archivo.");
        }));
    }
}
