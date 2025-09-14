package exp5_s5_konny_lagos;

import java.util.Scanner;
import java.util.ArrayList;

public class Exp5_S5_Konny_Lagos {

    // variables estaticas
    static String nombreTeatro = "Teatro Moro";
    static int capacidadSala = 100; 
    static int entradasDisponibles = capacidadSala;
    static int totalEntradasVendidas = 0;
    static int ingresosTotales = 0;

    // Lista de entradas vendidas
    static ArrayList<Entrada> entradasVendidas = new ArrayList<>();

    
    static class Entrada {
        int numero;
        String ubicacion;
        String tipoCliente;
        int precioFinal;

        Entrada(int numero, String ubicacion, String tipoCliente, int precioFinal) {
            this.numero = numero;
            this.ubicacion = ubicacion;
            this.tipoCliente = tipoCliente;
            this.precioFinal = precioFinal;
        }

        
        public String toString() {
            return "N: " + numero +
                   ", Ubicacion: " + ubicacion +
                   ", Cliente: " + tipoCliente +
                   ", Precio: $" + precioFinal;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contadorEntradas = 1;

        for (;;) {
            System.out.println("\n==== " + nombreTeatro.toUpperCase() + " ====");
            System.out.println("Capacidad total: " + capacidadSala);
            System.out.println("Entradas disponibles: " + entradasDisponibles);
            System.out.println("\n==== MENU PRINCIPAL ====");
            System.out.println("1 - Comprar Entrada");
            System.out.println("2 - Promociones");
            System.out.println("3 - Busqueda de Entrada");
            System.out.println("4 - Eliminacion de Entrada");
            System.out.println("5 - Salir");
            System.out.print("Ingrese una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: Debe ingresar un numero.");
                sc.next();
                continue;
            }
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    comprarEntrada(sc, contadorEntradas++);
                    break;

                case 2:
                    mostrarPromociones(sc, contadorEntradas);
                    contadorEntradas = entradasVendidas.size() + 1; 
                    break;

                case 3:
                    buscarEntrada(sc);
                    break;

                case 4:
                    eliminarEntrada(sc);
                    break;

                case 5:
                    System.out.println("\nSaliendo del sistema...");
                    System.out.println("Total de entradas vendidas: " + totalEntradasVendidas);
                    System.out.println("Entradas disponibles: " + entradasDisponibles);
                    System.out.println("Ingresos totales: $" + ingresosTotales);
                    return;

                default:
                    System.out.println("Opcion invalida.");
            }
        }
    }

    private static void comprarEntrada(Scanner sc, int numeroEntrada) {
        if (entradasDisponibles <= 0) {
            System.out.println("No hay mas entradas disponibles.");
            return;
        }

        System.out.println("\nSeleccione ubicacion:");
        System.out.println("1. VIP - $25000");
        System.out.println("2. Platea Baja - $15000");
        System.out.println("3. Platea Alta - $10000");
        System.out.println("4. Palco - $6000");
        System.out.print("Opcion: ");

        if (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un numero valido.");
            sc.next();
            return;
        }
        int ubicacion = sc.nextInt();
        sc.nextLine();

        int precioBase = 0;
        String nombreUbicacion = "";
        switch (ubicacion) {
            case 1: precioBase = 25000; nombreUbicacion = "VIP"; break;
            case 2: precioBase = 15000; nombreUbicacion = "Platea Baja"; break;
            case 3: precioBase = 10000; nombreUbicacion = "Platea Alta"; break;
            case 4: precioBase = 6000; nombreUbicacion = "Palco"; break;
            default:
                System.out.println("Ubicacion invalida.");
                return;
        }

        System.out.print("Tipo de cliente (normal/estudiante/tercera edad): ");
        String tipoCliente = sc.nextLine().toLowerCase();

        int descuento = 0;
        if (tipoCliente.equals("estudiante")) {
            descuento = (precioBase * 10) / 100;
        } else if (tipoCliente.contains("tercera")) {
            descuento = (precioBase * 15) / 100;
        }

        int precioFinal = precioBase - descuento;

        Entrada nueva = new Entrada(numeroEntrada, nombreUbicacion, tipoCliente, precioFinal);
        entradasVendidas.add(nueva);
        totalEntradasVendidas++;
        ingresosTotales += precioFinal;
        entradasDisponibles--;

        System.out.println("Entrada vendida: " + nueva);
        System.out.println("Total de ingresos: $" + ingresosTotales);
    }

    private static void comprarEntradaConPromo(Scanner sc, int numeroEntrada, String tipoCliente, int porcentaje) {
        if (entradasDisponibles <= 0) {
            System.out.println("No hay mas entradas disponibles.");
            return;
        }

        System.out.println("\nAplicando promocion para: " + tipoCliente.toUpperCase());
        System.out.println("Descuento: " + porcentaje + "%");

        System.out.println("Seleccione ubicacion:");
        System.out.println("1. VIP - $25000");
        System.out.println("2. Platea Baja - $15000");
        System.out.println("3. Platea Alta - $10000");
        System.out.println("4. Palco - $6000");
        System.out.print("Opcion: ");

        if (!sc.hasNextInt()) {
            System.out.println("Debe ingresar un numero valido.");
            sc.next();
            return;
        }
        int ubicacion = sc.nextInt();
        sc.nextLine();

        int precioBase = 0;
        String nombreUbicacion = "";
        switch (ubicacion) {
            case 1: precioBase = 25000; nombreUbicacion = "VIP"; break;
            case 2: precioBase = 15000; nombreUbicacion = "Platea Baja"; break;
            case 3: precioBase = 10000; nombreUbicacion = "Platea Alta"; break;
            case 4: precioBase = 6000; nombreUbicacion = "Palco"; break;
            default:
                System.out.println("Ubicacion invalida.");
                return;
        }

        int descuento = (precioBase * porcentaje) / 100;
        int precioFinal = precioBase - descuento;

        Entrada nueva = new Entrada(numeroEntrada, nombreUbicacion, tipoCliente, precioFinal);
        entradasVendidas.add(nueva);
        totalEntradasVendidas++;
        ingresosTotales += precioFinal;
        entradasDisponibles--;

        System.out.println("Entrada vendida con promocion: " + nueva);
        System.out.println("Total de ingresos: $" + ingresosTotales);
    }

    private static void mostrarPromociones(Scanner sc, int contadorEntradas) {
        System.out.println("\n--- PROMOCIONES DISPONIBLES ---");
        System.out.println("1. Descuento del 10% para estudiantes.");
        System.out.println("2. Descuento del 15% para tercera edad.");
        System.out.println("3. Compra 3 o mas entradas y obten 20% de descuento.");
        System.out.println("4. Volver al menu principal.");
        System.out.print("Seleccione opcion: ");

        if (!sc.hasNextInt()) {
            System.out.println("Entrada invalida. Regresando al menu...");
            sc.next();
            return;
        }
        int promo = sc.nextInt();
        sc.nextLine();

        if (promo == 1) {
            comprarEntradaConPromo(sc, contadorEntradas, "estudiante", 10);
        } else if (promo == 2) {
            comprarEntradaConPromo(sc, contadorEntradas, "tercera edad", 15);
        } else if (promo == 3) {
            System.out.print("¿Cuantas entradas desea comprar? ");
            if (!sc.hasNextInt()) {
                System.out.println("Cantidad invalida. Regresando al menu...");
                sc.next();
                return;
            }
            int cantidad = sc.nextInt();
            sc.nextLine();
            if (cantidad >= 3) {
                for (int i = 0; i < cantidad; i++) {
                    if (entradasDisponibles <= 0) {
                        System.out.println("No hay mas entradas disponibles.");
                        break;
                    }
                    comprarEntradaConPromo(sc, contadorEntradas + i, "promocion multiple", 20);
                }
            } else {
                System.out.println("La promocion aplica solo a partir de 3 entradas.");
            }
        } else {
            System.out.println("Regresando al menu...");
        }
    }

    private static void buscarEntrada(Scanner sc) {
        if (entradasVendidas.isEmpty()) {
            System.out.println("No hay entradas registradas.");
            return;
        }
        System.out.print("Ingrese numero, ubicacion o tipo de cliente a buscar: ");
        String criterio = sc.nextLine().toLowerCase();
        boolean encontrado = false;
        for (Entrada e : entradasVendidas) {
            if (String.valueOf(e.numero).equals(criterio) ||
                e.ubicacion.toLowerCase().contains(criterio) ||
                e.tipoCliente.toLowerCase().contains(criterio)) {
                System.out.println(e);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron entradas con ese criterio.");
        }
    }

    private static void eliminarEntrada(Scanner sc) {
        if (entradasVendidas.isEmpty()) {
            System.out.println("No hay entradas para eliminar.");
            return;
        }
        System.out.print("Ingrese el numero de la entrada a eliminar: ");
        if (!sc.hasNextInt()) {
            System.out.println("Numero invalido.");
            sc.next();
            return;
        }
        int numEliminar = sc.nextInt();
        sc.nextLine();
        Entrada eliminada = null;
        for (Entrada e : entradasVendidas) {
            if (e.numero == numEliminar) {
                eliminada = e;
                break;
            }
        }
        if (eliminada != null) {
            entradasVendidas.remove(eliminada);
            totalEntradasVendidas--;
            ingresosTotales -= eliminada.precioFinal;
            entradasDisponibles++;
            System.out.println("Entrada eliminada: " + eliminada);
        } else {
            System.out.println("Entrada no encontrada.");
        }
    }
}