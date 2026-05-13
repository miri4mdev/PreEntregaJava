import java.util.ArrayList;
import java.util.Scanner;

import util.Validator;

public class Main {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Producto> productos = new ArrayList<>();
    ArrayList<Pedido> pedidos = new ArrayList<>();

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    void run() {
        int opcion = 0;

        do {
            System.out.println("\n══════════════════════════════");
            System.out.println("     MENU PRINCIPAL             ");
            System.out.println("══════════════════════════════");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Crear pedido");
            System.out.println("5. Listar pedidos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = Validator.leerOpcion(scanner);
            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    listarProductos();
                    break;
                case 3:
                    buscarProducto();
                    break;
                case 4:
                    crearPedido();
                    break;
                case 5:
                    listarPedidos();
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 6);
    }

    // ================= PRODUCTOS =================

    void agregarProducto() {
        String nombre = Validator.leerTexto(scanner, "Ingrese el Nombre: ");

        double precio = Validator.leerPrecio(scanner, "Ingrese el Precio: ");
        
        int stock = Validator.leerEnteroPositivo(scanner, "Ingrese el Stock: ");

        productos.add(new Producto(nombre, precio, stock));
        System.out.println("Producto agregado.");
    }

    void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }

        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    Producto buscarProductoPedido(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    void buscarProducto() {
        System.out.print("\n── Ingrese nombre a buscar: ── \n");
        String busqueda = scanner.nextLine().toLowerCase().trim();

        ArrayList<Producto> resultados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(busqueda)) {
                resultados.add(p);
            }
        }

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            System.out.println("Resultados:");
            for (Producto p : resultados) {
                System.out.println(p);
            }
        }
    }
    // ================= PEDIDOS =================

    void crearPedido() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }

        Pedido pedido = new Pedido(pedidos.size() + 1);

        char continuar = 's';
        do {
            listarProductos();

            System.out.print("Ingrese ID del producto: ");
            int id = scanner.nextInt();

            Producto producto = buscarProductoPedido(id);

            if (producto == null) {
                System.out.println("Producto no encontrado.");
                continue;
            }

            System.out.print("Cantidad: ");
            int cantidad = scanner.nextInt();

            if (cantidad > producto.getStock()) {
                System.out.println("Stock insuficiente.");
                continue;
            }

            pedido.agregarDetalle(new DetallePedido(producto, cantidad));
            producto.reducirStock(cantidad);

            System.out.print("¿Agregar otro producto? (s/n): ");
            continuar = scanner.next().charAt(0);
            scanner.nextLine();

        } while (continuar == 's' || continuar == 'S');

        pedidos.add(pedido);
        System.out.println("Pedido creado.");
    }

    void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos.");
            return;
        }

        for (Pedido p : pedidos) {
            System.out.println("------------------");
            System.out.println(p);
        }
    }
}