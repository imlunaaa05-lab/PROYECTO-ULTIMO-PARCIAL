import java.util.ArrayList;
import java.util.Scanner;

// Se crea la clase Plato con sus respectivos atributos
class Plato {

    int id_plato;
    String nombre;
    double precio;
    String categoria;
    int disponibilidad;

    public Plato(int id_plato, String nombre, double precio, String categoria, int disponibilidad) {
        this.id_plato = id_plato;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.disponibilidad = disponibilidad;
    }

    public void mostrar_info() {
        System.out.println("""
ID: """ + id_plato + """
Nombre: """ + nombre + """
Precio: $""" + precio + """
Categoría: """ + categoria + """
Disponibles: """ + disponibilidad);
    }
}

// Se crea la clase Cliente con sus respectivos atributos
class Cliente {

    int id_cliente;
    String nombre;

    public Cliente(int id_cliente, String nombre) {
        this.id_cliente = id_cliente;
        this.nombre = nombre;
    }

    public void mostrar_info() {
        System.out.println("""
ID Cliente: """ + id_cliente + """
Nombre: """ + nombre);
    }
}

// Se crea la clase Pedido con sus respectivos atributos
class Pedido {

    int id_pedido;
    Cliente cliente;
    ArrayList<Plato> lista_platos;
    double total;
    String estado;

    public Pedido(int id_pedido, Cliente cliente) {
        this.id_pedido = id_pedido;
        this.cliente = cliente;
        this.lista_platos = new ArrayList<>();
        this.total = 0;
        this.estado = "Pendiente";
    }

    public void agregar_plato(Plato plato) {
        lista_platos.add(plato);
        total += plato.precio;
    }

    public void mostrar_pedido() {

        System.out.println("\nPedido #" + id_pedido);
        System.out.println("Cliente: " + cliente.nombre);
        System.out.println("Estado: " + estado);

        System.out.println("\nPlatos:");

        for (Plato plato : lista_platos) {
            System.out.println("- " + plato.nombre + " | $" + plato.precio);
        }

        System.out.println("\nTotal: $" + total);
    }
}

class Restaurante {

    ArrayList<Plato> platos;
    ArrayList<Cliente> clientes;
    ArrayList<Pedido> pedidos;

    public Restaurante() {
        platos = new ArrayList<>();
        clientes = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    
    // CRUD PLATOS / Menu

    public void agregar_plato(Plato plato) {
        platos.add(plato);
    }

    public void mostrar_menu() {

        if (platos.isEmpty()) {
            System.out.println("No hay platos registrados.");
            return;
        }

        System.out.println("\n========== MENÚ ==========");

        for (Plato plato : platos) {
            plato.mostrar_info();
        }
    }

    
    // CRUD CLIENTES

    public void agregar_cliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente agregado correctamente.");
    }

    public void mostrar_clientes() {

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        System.out.println("\n----- CLIENTES -----");

        for (Cliente cliente : clientes) {
            cliente.mostrar_info();
        }
    }

    
    // CRUD PEDIDOS

    public void agregar_pedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println("Pedido creado correctamente.");
    }

    public void mostrar_pedidos() {

        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        System.out.println("\n----- PEDIDOS -----");

        for (Pedido pedido : pedidos) {
            pedido.mostrar_pedido();
        }
    }

    
    // Actualizacion del estado del pedido

    public void actualizar_estado_pedido(int id_pedido, String nuevo_estado) {

        for (Pedido pedido : pedidos) {

            if (pedido.id_pedido == id_pedido) {
                pedido.estado = nuevo_estado;
                System.out.println("Estado actualizado.");
                return;
            }
        }

        System.out.println("Pedido no encontrado.");
    }

    
    // Eliminacion del pedido

    public void eliminar_pedido(int id_pedido) {

        for (Pedido pedido : pedidos) {

            if (pedido.id_pedido == id_pedido) {
                pedidos.remove(pedido);
                System.out.println("Pedido eliminado.");
                return;
            }
        }

        System.out.println("Pedido no encontrado.");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Restaurante restaurante = new Restaurante();

        
        // Creacion de platos Iniciales y el menu

        Plato plato1 = new Plato(1, "Perro Caliente", 12000, "Comida Rápida", 15);
        Plato plato2 = new Plato(2, "Hamburguesa", 18000, "Comida Rápida", 10);
        Plato plato3 = new Plato(3, "Pizza", 25000, "Comida Italiana", 8);
        Plato plato4 = new Plato(4, "Salchipapa", 15000, "Comida Rápida", 12);
        Plato plato5 = new Plato(5, "Empanadas", 3000, "Entrada", 30);

        restaurante.agregar_plato(plato1);
        restaurante.agregar_plato(plato2);
        restaurante.agregar_plato(plato3);
        restaurante.agregar_plato(plato4);
        restaurante.agregar_plato(plato5);

        while (true) {

            System.out.println("\n===== RESTAURANTE =====");
            System.out.println("1. Ver menú");
            System.out.println("2. Registrar cliente");
            System.out.println("3. Ver clientes");
            System.out.println("4. Crear pedido");
            System.out.println("5. Ver pedidos");
            System.out.println("6. Actualizar estado del pedido");
            System.out.println("7. Eliminar pedido");
            System.out.println("8. Salir");

            System.out.print("Seleccione una opción: ");
            String opcion = scanner.nextLine();

            
            // Accion para ver el menu

            if (opcion.equals("1")) {
                restaurante.mostrar_menu();
            }

            
            // Accion para registrar un cliente

            else if (opcion.equals("2")) {

                System.out.print("ID cliente: ");
                int id_cliente = Integer.parseInt(scanner.nextLine());

                System.out.print("Nombre: ");
                String nombre = scanner.nextLine();

                Cliente cliente = new Cliente(id_cliente, nombre);

                restaurante.agregar_cliente(cliente);
            }

            
            // Accion para ver los clientes disponibles

            else if (opcion.equals("3")) {
                restaurante.mostrar_clientes();
            }

            
            // Accion para crear el pedido

            else if (opcion.equals("4")) {

                System.out.print("ID pedido: ");
                int id_pedido = Integer.parseInt(scanner.nextLine());

                System.out.print("ID del cliente: ");
                int id_cliente = Integer.parseInt(scanner.nextLine());

                Cliente cliente_encontrado = null;

                for (Cliente cliente : restaurante.clientes) {

                    if (cliente.id_cliente == id_cliente) {
                        cliente_encontrado = cliente;
                        break;
                    }
                }

                if (cliente_encontrado == null) {
                    System.out.println("Cliente no encontrado.");
                    continue;
                }

                Pedido pedido = new Pedido(id_pedido, cliente_encontrado);

                while (true) {

                    restaurante.mostrar_menu();

                    System.out.print("ID del plato a agregar (0 para terminar): ");
                    int id_plato = Integer.parseInt(scanner.nextLine());

                    if (id_plato == 0) {
                        break;
                    }

                    for (Plato plato : restaurante.platos) {

                        if (plato.id_plato == id_plato) {
                            pedido.agregar_plato(plato);
                        }
                    }
                }

                restaurante.agregar_pedido(pedido);
            }

            
            // Accion para ver los pedidos

            else if (opcion.equals("5")) {
                restaurante.mostrar_pedidos();
            }

            
            // Accion para actualizar el estado de un pedido

            else if (opcion.equals("6")) {

                System.out.print("ID pedido: ");
                int id_pedido = Integer.parseInt(scanner.nextLine());

                System.out.print("Nuevo estado: ");
                String nuevo_estado = scanner.nextLine();

                restaurante.actualizar_estado_pedido(id_pedido, nuevo_estado);
            }

            
            // Accion para eliminar un pedido

            else if (opcion.equals("7")) {

                System.out.print("ID pedido: ");
                int id_pedido = Integer.parseInt(scanner.nextLine());

                restaurante.eliminar_pedido(id_pedido);
            }

            
            // SALIR

            else if (opcion.equals("8")) {
                System.out.println("Saliendo del sistema...");
                break;
            }

            else {
                System.out.println("Opción inválida.");
            }
        }

        scanner.close();
    }
}
