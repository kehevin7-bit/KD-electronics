package kdelectronics;

import java.util.Scanner;
import java.util.regex.Pattern;

public class MainInventario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();

        int opcion;
        do {
            System.out.println("\n*** KD-Electronics: administrador de Inventario ***");
            System.out.println("1. registrar producto");
            System.out.println("2. consultar producto por codigo");
            System.out.println("3. actualizar producto");
            System.out.println("4. eliminar producto (logico)");
            System.out.println("5. cerrar programa");
            System.out.print("seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("codigo: ");
                    String codigo = sc.nextLine();

                    //solo deja agregar letras y espacios 
                    String nombre;
                    do {
                        System.out.print("nombre: ");
                        nombre = sc.nextLine();
                        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", nombre)) {
                            System.out.println("️ aqui solo te permito letras.");
                        }
                    } while (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", nombre));

                    //solo letras y espacios
                    String descripcion;
                    do {
                        System.out.print("descripcion: ");
                        descripcion = sc.nextLine();
                        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", descripcion)) {
                            System.out.println("aqui solo te permito letras.");
                        }
                    } while (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", descripcion));

                    //solo los numeros para precios
                    double precioBase = 0;
                    boolean validoBase = false;
                    do {
                        System.out.print("precio base: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+(\\.[0-9]+)?$")) {
                            precioBase = Double.parseDouble(entrada);
                            validoBase = true;
                        } else {
                            System.out.println("solo usamos numeros aqui.");
                        }
                    } while (!validoBase);

                    //solo los numeros para los precios
                    double precioVenta = 0;
                    boolean validoVenta = false;
                    do {
                        System.out.print("precio venta: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+(\\.[0-9]+)?$")) {
                            precioVenta = Double.parseDouble(entrada);
                            validoVenta = true;
                        } else {
                            System.out.println("aqui solo numeros.");
                        }
                    } while (!validoVenta);

                    System.out.print("categoria: ");
                    String categoria = sc.nextLine();

                    //la cantidad solo le permitimos numeros tambien decimales
                    int cantidad = 0;
                    boolean validoCantidad = false;
                    do {
                        System.out.print("cantidad disponible: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+$")) {
                            cantidad = Integer.parseInt(entrada);
                            validoCantidad = true;
                        } else {
                            System.out.println("solo agregamos numeros en esta casilla.");
                        }
                    } while (!validoCantidad);

                    Producto nuevo = new Producto(codigo, nombre, descripcion, precioBase, precioVenta, categoria, cantidad);
                    inventario.agregarProducto(nuevo);
                }

                case 2 -> {
                    System.out.print("escribe el codigo del producto: ");
                    String codigo = sc.nextLine();
                    Producto encontrado = inventario.buscarPorCodigo(codigo);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("no esta ese codigo... intente otro");
                    }
                }

                case 3 -> {
                    System.out.print("codigo que desea actualizar: ");
                    String codigo = sc.nextLine();

                    //solo letras para los nombres que agreguemos
                    String nombre;
                    do {
                        System.out.print("nuevo nombre: ");
                        nombre = sc.nextLine();
                        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", nombre)) {
                            System.out.println("aqui solo letras para el producto.");
                        }
                    } while (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", nombre));

                    //solo dejamos letras y espacios para la descripcion
                    String descripcion;
                    do {
                        System.out.print("Nueva descripción: ");
                        descripcion = sc.nextLine();
                        if (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", descripcion)) {
                            System.out.println("aqui solo letras para descripcion.");
                        }
                    } while (!Pattern.matches("^[A-Za-zÁÉÍÓÚáéíóúñÑ ]+$", descripcion));

                    //aqui revisa precios sin error de letras 
                    double precioBase = 0;
                    boolean validoBase = false;
                    do {
                        System.out.print("nuevo precio base: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+(\\.[0-9]+)?$")) {
                            precioBase = Double.parseDouble(entrada);
                            validoBase = true;
                        } else {
                            System.out.println("aqui solo agrega numeros.");
                        }
                    } while (!validoBase);

                    double precioVenta = 0;
                    boolean validoVenta = false;
                    do {
                        System.out.print("nuevo precio venta: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+(\\.[0-9]+)?$")) {
                            precioVenta = Double.parseDouble(entrada);
                            validoVenta = true;
                        } else {
                            System.out.println("aqui solo agrega numeros.");
                        }
                    } while (!validoVenta);

                    System.out.print("nueva categoria: ");
                    String categoria = sc.nextLine();

                    int cantidad = 0;
                    boolean validoCantidad = false;
                    do {
                        System.out.print("nueva cantidad: ");
                        String entrada = sc.nextLine();
                        if (entrada.matches("^[0-9]+$")) {
                            cantidad = Integer.parseInt(entrada);
                            validoCantidad = true;
                        } else {
                            System.out.println("aqui solo numeros.");
                        }
                    } while (!validoCantidad);

                    boolean actualizado = inventario.actualizarProducto(codigo, nombre, descripcion, precioBase, precioVenta, categoria, cantidad);
                    if (!actualizado) {
                        System.out.println("no se encuentra el producto para actualizar.");
                    }
                }

                case 4 -> {
                    System.out.print("codigo del producto a eliminar: ");
                    String codigo = sc.nextLine();
                    boolean eliminado = inventario.eliminarProducto(codigo);
                    if (!eliminado) {
                        System.out.println(" este producto no se encuentra disponible.");
                    }
                }

                case 5 -> System.out.println("cerrando el sistema...");
                default -> System.out.println("error al selecionar la opcion.");
            }
        } while (opcion != 5);
    }
}

