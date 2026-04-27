import java.util.Scanner;

public class PrincipalJarra {

    private static Scanner teclado = new Scanner(System.in);

    /**
     * Clase principal del programa
     * @author noe
     * @version 1.0
     */
    
    public static void main(String[] args) {

        Jarra jarraA, jarraB;

        try {
            System.out.println("Capacidad de Jarra A:");
            int capacidadJarraA = Integer.parseInt(teclado.nextLine());
            jarraA = new Jarra(capacidadJarraA);

            System.out.println("Capacidad de Jarra B:");
            int capacidadJarraB = Integer.parseInt(teclado.nextLine());
            jarraB = new Jarra(capacidadJarraB);

            int opcion;

            do {
                opcion = mostrarMenuJarras();
                tratarMenuJarras(jarraA, jarraB, opcion);
            } while (opcion != 6);

        } catch (JarraException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Debes introducir un número válido.");
        }
    }

    private static int mostrarMenuJarras() {

        int opcion;

        do {
            System.out.println("1. Llenar jarra completamente");
            System.out.println("2. Vaciar jarra completamente");
            System.out.println("3. Volcar jarra A en B");
            System.out.println("4. Volcar jarra B en A");
            System.out.println("5. Ver estado de las jarras");
            System.out.println("6. Salir");
            opcion = Integer.parseInt(teclado.nextLine());

        } while (opcion < 1 || opcion > 6);

        return opcion;
    }

    private static void tratarMenuJarras(Jarra jarraA, Jarra jarraB, int opcion) {

        try {
            char eleccionJarra;

            switch (opcion) {

                case 1:
                    System.out.println("¿Qué jarra quieres llenar? (A/B)");
                    eleccionJarra = teclado.nextLine().toUpperCase().charAt(0);

                    if (eleccionJarra == 'A') {
                        jarraA.llenar();
                    } else if (eleccionJarra == 'B') {
                        jarraB.llenar();
                    } else {
                        System.out.println("Opción no válida.");
                        return;
                    }

                    System.out.println("La jarra se ha llenado completamente.");
                    break;

                case 2:
                    System.out.println("¿Qué jarra quieres vaciar? (A/B)");
                    eleccionJarra = teclado.nextLine().toUpperCase().charAt(0);

                    if (eleccionJarra == 'A') {
                        jarraA.vaciar();
                    } else if (eleccionJarra == 'B') {
                        jarraB.vaciar();
                    } else {
                        System.out.println("Opción no válida.");
                        return;
                    }

                    System.out.println("La jarra se ha vaciado completamente.");
                    break;

                case 3:
                    jarraA.volcarHacia(jarraB, jarraA.getCantidadAgua());
                    System.out.println("Se ha volcado la jarra A sobre la jarra B.");
                    break;

                case 4:
                    jarraB.volcarHacia(jarraA, jarraB.getCantidadAgua());
                    System.out.println("Se ha volcado la jarra B sobre la jarra A.");
                    break;

                case 5:
                    System.out.println("\nEstado actual:");
                    System.out.println(jarraA);
                    System.out.println(jarraB);

                    if (jarraA.estaLlena()) {
                        System.out.println("La jarra A está llena.");
                    }
                    if (jarraA.estaVacia()) {
                        System.out.println("La jarra A está vacía.");
                    }
                    if (jarraB.estaLlena()) {
                        System.out.println("La jarra B está llena.");
                    }
                    if (jarraB.estaVacia()) {
                        System.out.println("La jarra B está vacía.");
                    }
                    break;

                case 6:
                    System.out.println("Has salido del programa.");
                    System.out.println("Total de litros utilizados: "
                            + Jarra.getTotalAguaUtilizada() + "L");
                    break;
            }

        } catch (JarraException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}