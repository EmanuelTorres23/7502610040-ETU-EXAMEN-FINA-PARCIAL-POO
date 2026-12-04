package ui;

import domain.model.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ConsolaApp {

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        Empresa empresa = new Empresa(
                "900123456-7",
                "Grupo Empresarial ABC Ltda.",
                "Cartagena, Colombia",
                "3000000000",
                "contacto@grupoabc.com"
        );
        ColaAtencion cola = new ColaAtencion(LocalDate.now(), "ACTIVA");
        empresa.agregarColaAtencion(cola);

        int opcion;
        do {
            System.out.println("\n=== LAVADERO - GRUPO EMPRESARIAL ABC LTDA. ===");
            System.out.println("1. Ver información de la empresa");
            System.out.println("2. Probar flujo de cliente, automotor y orden de venta");
            System.out.println("3. Encolar vehículo y consultar turno");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingresa un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> System.out.println(empresa.obtenerInformacion());
                case 2 -> probarFlujoBasico();
                case 3 -> {
                    System.out.print("Placa del vehículo: ");
                    String placa = scanner.nextLine();
                    cola.encolarVehiculo(placa, LocalDateTime.now());
                    System.out.println(cola.consultarOrdenLlegada());
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void probarFlujoBasico() {
        Cliente cliente = new Cliente(
                "CC", "100200300", "Carlos", "Pérez",
                "3011112233", "carlos@correo.com", "Centro, Cartagena"
        );
        Automotor auto = new Automotor("ABC123", "Toyota", "Sedan", "Blanco");
        cliente.agregarAutomotor(auto);

        Empleado empleado = new Empleado(
                "CC", "100400500", "Ana", "Gómez",
                LocalDate.of(1998, 5, 12), "F", "ana@correo.com",
                "Manga, Cartagena", "3024445566", true
        );

        OrdenVenta orden = new OrdenVenta(
                "OV-001", LocalDate.now(), "CONTADO", cliente, auto, empleado
        );
        ItemOrdenServicio itemServicio = new ItemOrdenServicio(
                1, "SRV-01", "Lavado general", 1, 25000.0, 19.0, 0.0,
                "Lavado exterior e interior", 35
        );
        orden.agregarItemServicio(itemServicio);

        System.out.println(cliente.obtenerDatosContacto());
        System.out.println(auto.obtenerDetalle());
        System.out.println(orden.obtenerDetalleServicios());
        System.out.println("Total orden: " + orden.getValorTotal() + " | Tiempo estimado: " + orden.getTotalTiempoServicios() + " min");
    }
}