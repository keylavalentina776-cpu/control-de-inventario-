
import java.util.Scanner;

public class proyecto {

    static Scanner teclado = new Scanner(System.in);

    static String[] productos = new String[5];

    static double[][] inventario = new double[5][2];

    static int totalProductos = 0;

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\n CONTROL DE INVENTARIO");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Modificar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Calcular valor del inventario");
            System.out.println("7. Salir");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    registrarProducto();
                    break;

                case 2:
                    mostrarProductos();
                    break;

                case 3:
                    buscarProducto();
                    break;

                case 4:
                    modificarProducto();
                    break;

                case 5:
                    eliminarProducto();
                    break;

                case 6:
                    calcularInventario();
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 7);

        teclado.close();
    }

    public static void registrarProducto() {

        if (totalProductos >= 5) {

            System.out.println("No hay espacio para mas productos.");
            return;
        }

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = teclado.nextLine().trim();

        if (nombre.isEmpty()) {

            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        double precio = leerDouble("Ingrese el precio: ");

        int cantidad = leerEntero("Ingrese la cantidad: ");

        if (precio <= 0 || cantidad < 0) {

            System.out.println("Los datos ingresados son incorrectos.");
            return;
        }

        productos[totalProductos] = nombre;

        inventario[totalProductos][0] = precio;
        inventario[totalProductos][1] = cantidad;

        totalProductos++;

        System.out.println("Producto registrado correctamente.");
    }

    public static void mostrarProductos() {

        if (totalProductos == 0) {

            System.out.println("No hay productos registrados.");
            return;
        }

        System.out.println("\n INVENTARIO ");

        for (int i = 0; i < totalProductos; i++) {

            System.out.println("\nProducto: " + productos[i]);
            System.out.println("Precio: $" + inventario[i][0]);
            System.out.println("Cantidad disponible: "
                    + (int) inventario[i][1]);
        }
    }

    public static void buscarProducto() {

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = teclado.nextLine().trim();

        boolean encontrado = false;

        for (int i = 0; i < totalProductos; i++) {

            if (productos[i].equalsIgnoreCase(nombre)) {

                System.out.println("Producto encontrado.");
                System.out.println("Nombre: " + productos[i]);
                System.out.println("Precio: $" + inventario[i][0]);
                System.out.println("Cantidad: " + (int) inventario[i][1]);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {

            System.out.println("Producto no encontrado.");
        }
    }

    public static void modificarProducto() {

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = teclado.nextLine().trim();

        boolean encontrado = false;

        for (int i = 0; i < totalProductos; i++) {

            if (productos[i].equalsIgnoreCase(nombre)) {

                double precio = leerDouble("Ingrese el nuevo precio: ");
                int cantidad = leerEntero("Ingrese la nueva cantidad: ");

                if (precio > 0 && cantidad >= 0) {

                    inventario[i][0] = precio;
                    inventario[i][1] = cantidad;

                    System.out.println("Producto modificado correctamente.");

                } else {

                    System.out.println("Datos incorrectos.");
                }

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {

            System.out.println("Producto no encontrado.");
        }
    }

    public static void eliminarProducto() {

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = teclado.nextLine().trim();

        boolean encontrado = false;

        for (int i = 0; i < totalProductos; i++) {

            if (productos[i].equalsIgnoreCase(nombre)) {

                for (int j = i; j < totalProductos - 1; j++) {

                    productos[j] = productos[j + 1];

                    inventario[j][0] = inventario[j + 1][0];
                    inventario[j][1] = inventario[j + 1][1];
                }

                totalProductos--;

                System.out.println("Producto eliminado correctamente.");

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {

            System.out.println("Producto no encontrado.");
        }
    }

    public static void calcularInventario() {

        double total = 0;

        for (int i = 0; i < totalProductos; i++) {

            total = total + (inventario[i][0] * inventario[i][1]);
        }

        System.out.println("Valor total del inventario: $" + total);
    }

    public static int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {

                return Integer.parseInt(teclado.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {

                double numero = Double.parseDouble(
                        teclado.nextLine().replace(',', '.'));

                if (Double.isFinite(numero)) {
                    return numero;
                }

                System.out.println("Ingrese un precio valido.");

            } catch (NumberFormatException e) {

                System.out.println("Ingrese un precio valido.");
            }
        }
    }
}
