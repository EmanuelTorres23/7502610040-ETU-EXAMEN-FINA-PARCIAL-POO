package ui;

import domain.model.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsolaApp {

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Automotor> automotores = new ArrayList<>();
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Cargo> cargos = new ArrayList<>();
    private final List<Funcion> funciones = new ArrayList<>();
    private final List<Contrato> contratos = new ArrayList<>();

    private final List<Categoria> categorias = new ArrayList<>();
    private final List<Producto> productos = new ArrayList<>();
    private final List<Servicio> servicios = new ArrayList<>();
    private final List<Proveedor> proveedores = new ArrayList<>();
    private Catalogo catalogo = new Catalogo(LocalDate.now());

    private final List<Cotizacion> cotizaciones = new ArrayList<>();
    private final List<ItemCotizacion> itemsCotizacion = new ArrayList<>();
    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<ItemPedido> itemsPedido = new ArrayList<>();
    private final List<OrdenVenta> ordenesVenta = new ArrayList<>();
    private final List<ItemOrdenProducto> itemsOrdenProducto = new ArrayList<>();
    private final List<ItemOrdenServicio> itemsOrdenServicio = new ArrayList<>();
    private final List<CopiaOrdenVenta> copiasOrden = new ArrayList<>();
    private final List<ComprobantePago> comprobantes = new ArrayList<>();

    private Empresa empresa = new Empresa(
            "900123456-7",
            "Grupo Empresarial ABC Ltda.",
            "Cartagena, Colombia",
            "3000000000",
            "contacto@grupoabc.com"
    );
    private final List<AreaTrabajo> areas = new ArrayList<>();
    private final List<Cubiculo> cubiculos = new ArrayList<>();
    private final List<Bodega> bodegas = new ArrayList<>();
    private final List<RegistroInventario> registrosInventario = new ArrayList<>();
    private ColaAtencion colaAtencion = new ColaAtencion(LocalDate.now(), "ACTIVA");
    private final List<NotaCorreccionPedido> notasCorreccion = new ArrayList<>();
    private final List<ItemNotaCorreccion> itemsNota = new ArrayList<>();

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        empresa.agregarColaAtencion(colaAtencion);

        int opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println("  EJERCICIO 28 - LAVADERO (GRUPO ABC LTDA)");
            System.out.println("==========================================");
            System.out.println("1. Bloque 1: Cliente, Automotor, Empleado, Cargo, Funcion, Contrato");
            System.out.println("2. Bloque 2: Categoria, Producto, Servicio, Catalogo, Proveedor");
            System.out.println("3. Bloque 3: Cotizacion, Pedido, OrdenVenta, Copia, Comprobante");
            System.out.println("4. Bloque 4: Empresa, AreaTrabajo, Cubiculo, Bodega, Inventario, Cola, Correccion");
            System.out.println("5. Cargar y consultar flujo completo de las 29 clases");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingresa un numero valido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> menuBloque1(scanner);
                case 2 -> menuBloque2(scanner);
                case 3 -> menuBloque3(scanner);
                case 4 -> menuBloque4(scanner);
                case 5 -> ejecutarYMostrarTodasLasClases();
                case 0 -> System.out.println("Cerrando aplicacion...");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void menuBloque1(Scanner scanner) {
        System.out.println("\n--- Bloque 1: Personas, Vehiculos y Contratos ---");
        System.out.print("Nombre del cliente: ");
        String nomCli = scanner.nextLine().trim();
        if (nomCli.isEmpty()) {
            nomCli = "Carlos";
        }

        System.out.print("Apellido del cliente (o Enter para dejar Perez): ");
        String apeCli = scanner.nextLine().trim();
        if (apeCli.isEmpty()) {
            apeCli = "Perez";
        }

        Cliente cli = new Cliente("CC", "1001", nomCli, apeCli, "3001112233", "cli@correo.com", "Cartagena");
        clientes.add(cli);

        System.out.print("Placa del automotor: ");
        String placa = scanner.nextLine().trim();
        if (placa.isEmpty()) {
            placa = "ABC123";
        }

        System.out.print("Marca del automotor (o Enter para Mazda): ");
        String marca = scanner.nextLine().trim();
        if (marca.isEmpty()) {
            marca = "Mazda";
        }

        System.out.print("Tipo de automotor (ej. Sedan, SUV, Camioneta): ");
        String tipoAuto = scanner.nextLine().trim();
        if (tipoAuto.isEmpty()) {
            tipoAuto = "Sedan";
        }

        System.out.print("Color del automotor (o Enter para Gris): ");
        String color = scanner.nextLine().trim();
        if (color.isEmpty()) {
            color = "Gris";
        }

        Automotor auto = new Automotor(placa, marca, tipoAuto, color);
        automotores.add(auto);
        cli.agregarAutomotor(auto);

        Funcion func = new Funcion("F-01", "Lavado de autos", "Limpieza interior y exterior");
        funciones.add(func);

        Cargo cargo = new Cargo("C-01", "Operario de Lavado", "Turno diurno");
        cargo.agregarFuncion(func);
        cargos.add(cargo);

        Empleado emp = new Empleado("CC", "2002", "Luis", "Mendoza", LocalDate.of(1999, 3, 15),
                "M", "luis@correo.com", "Manga", "3004445566", true);
        empleados.add(emp);

        Contrato cont = new Contrato("CT-01", LocalDate.now(), LocalDate.now().plusMonths(6),
                1500000.0, "Diurno", cargo);
        emp.agregarContrato(cont);
        contratos.add(cont);

        System.out.println("Creados y consultados:");
        System.out.println("  Cliente: " + cli.obtenerDatosContacto());
        System.out.println("  Automotor: " + auto.obtenerDetalle());
        System.out.println("  Cargo: " + cargo.getNombre() + " (" + cargo.getDescripcion() + ")");
        System.out.println("  Funciones: " + cargo.describirFunciones());
        System.out.println("  Empleado: " + emp.obtenerInformacionPersonal());
        System.out.println("  Contrato: " + cont.obtenerDetalle());
    }
    private void menuBloque2(Scanner scanner) {
        System.out.println("\n--- Bloque 2: Catalogo, Productos, Servicios y Proveedor ---");
        System.out.print("Nombre de categoria: ");
        String nomCat = scanner.nextLine();
        Categoria cat = new Categoria("CAT-01", nomCat, "icono_lavado");
        categorias.add(cat);
        catalogo.agregarCategoria(cat);

        Producto prod = new Producto("PRD-01", "Shampoo automotriz", 32000.0, "Galón limpiador",
                19.0, true, "Sonax", "Galon", 15, 5, cat);
        productos.add(prod);
        cat.agregarProducto(prod);
        catalogo.agregarProducto(prod);

        Servicio serv = new Servicio("SRV-01", "Lavado y polichado", "Servicio completo", 45000.0,
                "img_serv.png", true, 19.0, 45, cat);
        servicios.add(serv);
        cat.agregarServicio(serv);
        catalogo.agregarServicio(serv);

        Proveedor prov = new Proveedor("800999888-1", "Insumos del Caribe S.A.S.",
                "Bazurto, Cartagena", "3017778899", "ventas@insumoscaribe.com");
        prov.agregarProducto(prod);
        proveedores.add(prov);

        System.out.println("Creados y consultados:");
        System.out.println("  " + cat.obtenerDetalle());
        System.out.println("  " + prod.obtenerDetalle());
        System.out.println("  " + serv.obtenerDetalle());
        System.out.println("  " + prov.obtenerDatos());
        System.out.println("  " + catalogo.consultarCategorias());
    }

    private void menuBloque3(Scanner scanner) {
        System.out.println("\n--- Bloque 3: Cotizacion, Pedido, OrdenVenta, Copia y Comprobante ---");
        Cliente cli = clientes.isEmpty()
                ? new Cliente("CC", "1001", "Cliente Demo", "Prueba", "3001112233", "c@demo.com", "Cartagena")
                : clientes.get(0);
        Empleado emp = empleados.isEmpty()
                ? new Empleado("CC", "2002", "Empleado Demo", "Prueba", LocalDate.of(1998, 1, 10),
                "M", "e@demo.com", "Cartagena", "3002223344", true)
                : empleados.get(0);
        Automotor auto = automotores.isEmpty()
                ? new Automotor("QWE123", "Chevrolet", "Camioneta", "Negro")
                : automotores.get(0);
        Proveedor prov = proveedores.isEmpty()
                ? new Proveedor("800111222-3", "Proveedor Demo", "Cartagena", "3005556677", "p@demo.com")
                : proveedores.get(0);

        ItemCotizacion itemCot = new ItemCotizacion(1, "PRD-01", "Shampoo", "Sonax",
                "Galon", 6, 30000.0, 2000.0, 19.0);
        itemsCotizacion.add(itemCot);

        Cotizacion cot = new Cotizacion("COT-01", LocalDate.now(), LocalDate.now().plusDays(15),
                5, "VIGENTE", cli, emp);
        cot.agregarItem(itemCot);
        cotizaciones.add(cot);

        ItemPedido itemPed = new ItemPedido(1, "PRD-01", "Shampoo", "Sonax", 5, 28000.0, 19.0, 0.0, true);
        itemsPedido.add(itemPed);

        Pedido ped = new Pedido("PED-01", LocalDate.now(), LocalDate.now().plusDays(2), "ENVIADO", prov, cot);
        ped.agregarItem(itemPed);
        pedidos.add(ped);

        OrdenVenta orden = new OrdenVenta("OV-01", LocalDate.now(), "CONTADO", cli, auto, emp);
        ItemOrdenProducto iop = new ItemOrdenProducto(1, "PRD-01", "Shampoo", 32000.0, 19.0, 1, 0.0);
        ItemOrdenServicio ios = new ItemOrdenServicio(1, "SRV-01", "Lavado general", 1, 40000.0, 19.0, 0.0, "Lavado completo", 30);
        itemsOrdenProducto.add(iop);
        itemsOrdenServicio.add(ios);
        orden.agregarItemProducto(iop);
        orden.agregarItemServicio(ios);
        ordenesVenta.add(orden);

        CopiaOrdenVenta copia = orden.generarCopiaCliente();
        copiasOrden.add(copia);

        ComprobantePago comp = new ComprobantePago("TRX-01", LocalDate.now(), cli.obtenerDatosContacto(),
                prov.obtenerDatos(), "Pago en efectivo", orden.getValorTotal(), "CTA-001");
        comp.setOrdenVenta(orden);
        comp.setPedido(ped);
        comprobantes.add(comp);

        System.out.print("Escribe un codigo de referencia para la orden o deja vacio: ");
        String ref = scanner.nextLine();
        if (!ref.isBlank()) {
            orden.setTipo(ref);
        }

        System.out.println("Creados y consultados:");
        System.out.println("  " + cot.obtenerDetalle());
        System.out.println("  " + ped.consultarEstado());
        System.out.println("  " + orden.obtenerDetalleProductos());
        System.out.println("  " + orden.obtenerDetalleServicios());
        System.out.println("  " + copia.obtenerCopia());
        System.out.println("  " + comp.obtenerCopia());
    }

    private void menuBloque4(Scanner scanner) {
        System.out.println("\n--- Bloque 4: Empresa, Areas, Cubiculos, Bodega, Inventario, Cola y Correccion ---");
        AreaTrabajo area = new AreaTrabajo("AR-01", "Zona de Lavado", "Lavado y detallado", "DISPONIBLE");
        Cubiculo cub = new Cubiculo("CUB-01", "Bahia 1", "Zona de Lavado", "DISPONIBLE");
        cub.setAreaTrabajo(area);
        area.agregarCubiculo(cub);
        areas.add(area);
        cubiculos.add(cub);
        empresa.agregarAreaTrabajo(area);

        Bodega bod = new Bodega("BOD-01", "Bodega Principal", "Patio trasero");
        RegistroInventario reg = new RegistroInventario("PRD-01", 10, 25000.0, 24000.0, 32000.0, LocalDate.now());
        bod.almacenarProducto("PRD-01", "Galon", 5);
        bod.getRegistros().add(reg);
        bodegas.add(bod);
        registrosInventario.add(reg);
        empresa.agregarBodega(bod);

        System.out.print("Placa para encolar en turno: ");
        String placa = scanner.nextLine();
        colaAtencion.encolarVehiculo(placa, LocalDateTime.now());
        colaAtencion.actualizarTurno();

        Pedido pedRef = pedidos.isEmpty() ? new Pedido() : pedidos.get(0);
        ItemNotaCorreccion itemNota = new ItemNotaCorreccion(1, "PRD-01", "Sonax", "Shampoo",
                28000.0, 19.0, 0.0, 30000.0, 2, 0.0);
        itemsNota.add(itemNota);

        NotaCorreccionPedido nota = new NotaCorreccionPedido("NC-01", LocalDate.now(),
                LocalDate.now().plusDays(3), "PED-01", empresa.obtenerInformacion(),
                "Proveedor Lavadero", pedRef);
        nota.agregarItem(itemNota);
        notasCorreccion.add(nota);

        System.out.println("Creados y consultados:");
        System.out.println("  " + empresa.obtenerInformacion());
        System.out.println("  " + area.obtenerDetalle());
        System.out.println("  " + cub.obtenerDetalle());
        System.out.println("  " + bod.consultarProductosPorAgotarse());
        System.out.println("  " + colaAtencion.consultarOrdenLlegada());
        System.out.println("  " + nota.obtenerDetalle() + " | " + nota.obtenerTotales());
    }

    private void ejecutarYMostrarTodasLasClases() {
        System.out.println("\n>>> EJECUTANDO FLUJOS DE LOS 4 BLOQUES (29 CLASES) <<<");
        Funcion f = new Funcion("FN-1", "Lavado", "Lavado general");
        Cargo c = new Cargo("CG-1", "Lavador", "Tiempo completo");
        c.agregarFuncion(f);
        Empleado e = new Empleado("CC", "123", "Carlos", "Ramos", LocalDate.of(1997, 6, 20),
                "M", "c@abc.com", "Cartagena", "3000000001", true);
        Contrato ct = new Contrato("CNT-1", LocalDate.now(), LocalDate.now().plusYears(1),
                1400000.0, "Diurno", c);
        e.agregarContrato(ct);

        Cliente cl = new Cliente("CC", "456", "Laura", "Diaz", "3000000002", "l@abc.com", "Cartagena");
        Automotor au = new Automotor("ABC123", "Kia", "SUV", "Azul");
        cl.agregarAutomotor(au);

        Categoria cat = new Categoria("CAT-1", "Estetica", "icon");
        Producto pr = new Producto("PR-1", "Cera", 25000.0, "Cera liquida", 19.0, true, "3M", "Frasco", 8, 3, cat);
        Servicio sr = new Servicio("SR-1", "Lavado motor", "Limpieza a vapor", 35000.0, "img", true, 19.0, 30, cat);
        Catalogo catlg = new Catalogo(LocalDate.now());
        catlg.agregarCategoria(cat);
        catlg.agregarProducto(pr);
        catlg.agregarServicio(sr);
        Proveedor pv = new Proveedor("900111", "Distribuidora ABC", "Cartagena", "3000000003", "d@abc.com");
        pv.agregarProducto(pr);

        ItemCotizacion ic = new ItemCotizacion(1, "PR-1", "Cera", "3M", "Cera", 3, 25000.0, 0.0, 19.0);
        Cotizacion cot = new Cotizacion("COT-1", LocalDate.now(), LocalDate.now().plusDays(10), 3, "ABIERTA", cl, e);
        cot.agregarItem(ic);
        ItemPedido ip = new ItemPedido(1, "PR-1", "Cera", "3M", 4, 22000.0, 19.0, 0.0, true);
        Pedido ped = new Pedido("PED-1", LocalDate.now(), LocalDate.now().plusDays(2), "CREADO", pv, cot);
        ped.agregarItem(ip);
        OrdenVenta ov = new OrdenVenta("OV-1", LocalDate.now(), "CONTADO", cl, au, e);
        ItemOrdenProducto iop = new ItemOrdenProducto(1, "PR-1", "Cera", 25000.0, 19.0, 1, 0.0);
        ItemOrdenServicio ios = new ItemOrdenServicio(1, "SR-1", "Lavado motor", 1, 35000.0, 19.0, 0.0, "Vapor", 30);
        ov.agregarItemProducto(iop);
        ov.agregarItemServicio(ios);
        CopiaOrdenVenta cop = ov.generarCopiaCliente();
        ComprobantePago cmp = new ComprobantePago("CMP-1", LocalDate.now(), cl.obtenerDatosContacto(),
                pv.obtenerDatos(), "Transferencia", ov.getValorTotal(), "CTA-100");
        cmp.setOrdenVenta(ov);
        cmp.setPedido(ped);

        AreaTrabajo ar = new AreaTrabajo("AR-1", "Lavado", "Area principal", "ACTIVA");
        Cubiculo cb = new Cubiculo("CB-1", "Cubiculo 1", "Lavado", "DISPONIBLE");
        cb.setAreaTrabajo(ar);
        ar.agregarCubiculo(cb);
        Bodega bd = new Bodega("BD-1", "Bodega 1", "Central");
        RegistroInventario ri = new RegistroInventario("PR-1", 8, 22000.0, 21000.0, 25000.0, LocalDate.now());
        bd.getRegistros().add(ri);
        ColaAtencion cola = new ColaAtencion(LocalDate.now(), "ACTIVA");
        cola.encolarVehiculo("ABC123", LocalDateTime.now());
        cola.actualizarTurno();
        ItemNotaCorreccion inc = new ItemNotaCorreccion(1, "PR-1", "3M", "Cera", 22000.0, 19.0, 0.0, 23000.0, 1, 0.0);
        NotaCorreccionPedido ncp = new NotaCorreccionPedido("NC-1", LocalDate.now(), LocalDate.now().plusDays(5),
                "PED-1", empresa.obtenerInformacion(), pv.obtenerDatos(), ped);
        ncp.agregarItem(inc);

        System.out.println(empresa.obtenerInformacion());
        System.out.println(cl.obtenerDatosContacto() + " | " + au.obtenerDetalle());
        System.out.println(e.obtenerInformacionPersonal() + " | " + c.getNombre() + " | " + c.describirFunciones() + " | " + ct.obtenerDetalle());
        System.out.println(cat.obtenerDetalle() + " | " + pr.obtenerDetalle() + " | " + sr.obtenerDetalle() + " | " + pv.obtenerDatos());
        System.out.println(catlg.consultarCategorias());
        System.out.println(cot.obtenerDetalle() + " | " + ped.consultarEstado());
        System.out.println(ov.obtenerDetalleProductos() + " | " + ov.obtenerDetalleServicios() + " | " + cop.obtenerCopia() + " | " + cmp.obtenerCopia());
        System.out.println(ar.obtenerDetalle() + " | " + cb.obtenerDetalle() + " | " + bd.consultarProductosPorAgotarse());
        System.out.println(cola.consultarOrdenLlegada() + " | " + ncp.obtenerDetalle() + " | " + ncp.obtenerTotales());
    }
}