package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // TODO: constants del sistema
    // - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    // - IVA = 21 (%)

    static final int estandardCap = 30;
    static final int suiteCap = 20;
    static final int deluxeCap = 10;
    static final double iva = 0.21;

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    // - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    static HashMap<String, Double> precioHabitaciones = new HashMap<>();
    // - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    static HashMap<String, Double> precioServicios = new HashMap<>();
    // - Disponibilitat per tipus d'habitació
    static HashMap<String, Integer> disponibilidadTiposHabitaciones = new HashMap<>();
    // - Reserves (clau = codi de reserva de 3 dígits) se guarda un array list con
    // datos de la reserva tipo de habitación (pos 0), precio total con IVA (pos 1)
    // y servicios (pos 2+)
    static HashMap<String, ArrayList<String>> reservas = new HashMap<>();
    // -Capacidad inicial de las habitaciones según su tipo (consulta)
    static HashMap<String, Integer> capacidadInicialHabitaciones = new HashMap<>();

    static Scanner sc = new Scanner(System.in); // creo un scanner para leer los datos introducidos. Lo he sacado fuera
                                                // del main para poder usarlo en otros métodos y le he añadido static.

    public static void main(String[] args) {

        // He establecido la disponiblidad inicial de las habitaciones, los precios de
        // las mismas y el precio de los servicios en los HashMaps correspondientes
        inicialitzarPreus();
        capacidadInicialHabitaciones.put("Estandar", estandardCap);
        capacidadInicialHabitaciones.put("Suite", suiteCap);
        capacidadInicialHabitaciones.put("Deluxe", deluxeCap);

        disponibilidadTiposHabitaciones.put("Estandar", estandardCap);
        disponibilidadTiposHabitaciones.put("Suite", suiteCap);
        disponibilidadTiposHabitaciones.put("Deluxe", deluxeCap);

        // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)

        int opcio = 0;
        do {
            mostrarMenu();
            System.out.print("Introdueix una opció: ");
            opcio = sc.nextInt();
            sc.nextLine(); // Neteja buffer
            gestionarOpcio(opcio);
        } while (opcio != 6);
        sc.close();
    }

    // TODO: implementa, com a mínim, aquestes funcions:

    // inicialitzarPreus()

    public static void inicialitzarPreus() {
        precioHabitaciones.put("Estandar", 50.0);
        precioHabitaciones.put("Suite", 100.0);
        precioHabitaciones.put("Deluxe", 150.0);
        precioServicios.put("Esmorzar", 10.0);
        precioServicios.put("Gimnàs", 15.0);
        precioServicios.put("Spa", 20.0);
        precioServicios.put("Piscina", 25.0);
    }
    // mostrarMenu(),

    public static void mostrarMenu() {
        System.out.println("=====Gestió de reserves de l'hotel=====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
    }

    // gestionarOpcio(int),

    public static void gestionarOpcio(int opcio) {
        switch (opcio) {
            case 1:
                reservarHabitacio();
                break;
            case 2:
                alliberarHabitacio();
                break;
            case 3:
                consultarDisponibilitat();
                break;
            case 4:
                obtindreReserva();
                break;
            case 5:
                obtindreReservaPerTipus();
                break;
            case 6:
                System.out.println("Sortint del programa...");
                break;

            default:
                System.out.println("Opció no vàlida. Torna-ho a intentar.");
        }
    }

    // reservarHabitacio(),
    public static void reservarHabitacio() {
        // Muestro los tipos de habitación tipos disponibles con su precio y que se
        // puedan elegir.
        String[] tipusHabitacions = { "Estandar", "Suite", "Deluxe" };
        System.out.println("\nTipus d'habitació disponibles:");
        for (int i = 0; i < tipusHabitacions.length; i++) {
            String tipus = tipusHabitacions[i];
            int lliures = disponibilidadTiposHabitaciones.get(tipus);
            double preu = precioHabitaciones.get(tipus);
            System.out.println("- " + tipus + " (" + lliures + " disponibles) - " + preu + " EUR per nit");
        }

        System.out.print("Introdueix un tipus d'habitació: 1(Estàndard), 2(Suite) o 3(Deluxe): ");
        int opcioHab = sc.nextInt();
        sc.nextLine();

        String tipusHabitacio = "";
        switch (opcioHab) {
            case 1:
                tipusHabitacio = "Estandar";
                break;
            case 2:
                tipusHabitacio = "Suite";
                break;
            case 3:
                tipusHabitacio = "Deluxe";
                break;
            case 0:
                return;
            default:
                System.out.println("Opció no vàlida.");
                return;
        }

        // Comprobar disponibilidad antes de pedir servicios
        int disponibles = disponibilidadTiposHabitaciones.get(tipusHabitacio);
        if (disponibles <= 0) {
            System.out.println("No queden habitacions disponibles");
            return;
        }

        // Elegir servicios adicionales (no se pueden repetir)
        ArrayList<String> serveisTriats = new ArrayList<>();
        System.out.println("\nSelecciona un servei addicional:");
        System.out.println(
                "Opcions: 1(Esmorzar - 10 EUR), 2(Gimnàs - 15 EUR), 3(Spa - 20 EUR), 4(Piscina - 25 EUR) o 0(Finalitzar)");

        int opcioServei = 0;
        do {
            System.out.print("Introdueix el servei: ");
            opcioServei = sc.nextInt();
            sc.nextLine();

            String servei = "";
            switch (opcioServei) {
                case 1:
                    servei = "Esmorzar";
                    break;
                case 2:
                    servei = "Gimnàs";
                    break;
                case 3:
                    servei = "Spa";
                    break;
                case 4:
                    servei = "Piscina";
                    break;
                case 0:
                    System.out.println("S'ha finalitzat la introducció de serveis adicionals");
                    break;
                default:
                    System.out.println("Servei no vàlid.");
                    break;
            }

            if (!servei.isEmpty()) {
                if (serveisTriats.contains(servei)) {
                    System.out.println("Aquest servei ja està afegit.");
                } else {
                    serveisTriats.add(servei);
                }
            }
        } while (opcioServei != 0);

        // Calculo precio, genero el código de la reserva, la guardo en el hasshmap de
        // la reserva y resto la disponibilidad
        double preuTotal = calcularPreuTotal(tipusHabitacio, serveisTriats);
        String preuFormatat = String.format("%.2f", preuTotal);
        String codi = generarCodiReserva();

        ArrayList<String> dadesReserva = new ArrayList<>();
        dadesReserva.add(tipusHabitacio); // Posición 0: tipo de habitación
        dadesReserva.add(preuFormatat); // Posición 1: precio total con IVA
        for (int i = 0; i < serveisTriats.size(); i++) {
            dadesReserva.add(serveisTriats.get(i)); // Posiciones 2..: servicios elegidos
        }

        reservas.put(codi, dadesReserva);
        disponibilidadTiposHabitaciones.put(tipusHabitacio, disponibles - 1);

        // Mostrar confirmación
        System.out.println("Reserva creada correctament.");
        System.out.println("======================================");
        System.out.println("Codi de reserva: " + codi);
        System.out.println("--------------------------------------");
        System.out.println("Preu total de la reserva: " + preuFormatat + " EUR\n");
    }

    // alliberarHabitacio(),
    public static void alliberarHabitacio() {
        // Pido al usuario el código de la reserva que quiere liberar
        System.out.println("\n--- Alliberar una habitació ---");
        System.out.print("Introdueix el codi de reserva (0 per a sortir): ");
        String codi = sc.nextLine(); // Leo el código

        // Si el usuario escribe "0", cancelamos y volvemos al menú principal
        if (codi.equals("0")) {
            return;
        }

        // Compruebo si ese código existe en el HashMap de reservas
        if (!reservas.containsKey(codi)) { // Si no existe, muestro un mensaje de error y salgo
            System.out.println("Codi de reserva no trobat.");
            return;
        }

        // Antes de borrar la reserva, recuperamos la lista para saber qué tipo de
        // habitación era (la posición 0)
        ArrayList<String> dades = reservas.get(codi);
        String tipusHabitacio = dades.get(0);

        // Elimino la reserva del HashMap usando su código
        reservas.remove(codi);

        // Tengo que traercuántas habitaciones libres había de ese tipo y sumarle 1
        int disponibles = disponibilidadTiposHabitaciones.get(tipusHabitacio);
        disponibilidadTiposHabitaciones.put(tipusHabitacio, disponibles + 1);

        // Confirmo al usuario que la habitación ha sido liberada correctamente
        System.out.println("Reserva " + codi + " alliberada correctament.");
    }

    // consultarDisponibilitat(),
    public static void consultarDisponibilitat() {
        String[] tipusHabitacions = { "Estandar", "Suite", "Deluxe" }; // Array con el tipo de habitaciones
        System.out.println("\n--- Disponibilitat d'habitacions ---");

        for (int i = 0; i < tipusHabitacions.length; i++) { // este bucle recorre el array de los tipos de habitaciones
                                                            // y obtiene la disponibilidad y la capacidad de cada una (a
                                                            // partir de los hashmap)
            String tipus = tipusHabitacions[i];
            int lliures = disponibilidadTiposHabitaciones.get(tipus);
            int ocupades = capacidadInicialHabitaciones.get(tipus) - lliures;
            System.out.println(tipus + ": " + lliures + " lliures, " + ocupades + " ocupades");
        }
    }

    // obtindreReserva(),
    public static void obtindreReserva() {
        // Pido el código de la reserva que se quiere consultar
        System.out.print("Introdueix el codi de reserva: ");
        String codi = sc.nextLine();

        // Si escribe "0", volvemos al menú sin hacer nada
        if (codi.equals("0")) {
            return;
        }

        // Si el código no existe en el HashMap, se avisa de que no se ha encontrado y
        // salimos
        if (!reservas.containsKey(codi)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }

        // Obtenemos la lista con todos los datos de esa reserva con el .get según el
        // código de la reserva
        ArrayList<String> dades = reservas.get(codi);

        // Se muestranlos datos código, tipo (posición 0) y precio total (posición 1)
        System.out.println("Dades de la reserva:");
        System.out.println("- Codi de reserva: " + codi);
        System.out.println("- Tipus d'habitació: " + dades.get(0));
        System.out.println("- Preu total: " + dades.get(1) + " EUR");
        System.out.println("- Serveis adicionals:");

        // Si la lista solo tiene 2 elementos (tipo y precio), es que no contrató ningún
        // servicio
        if (dades.size() == 2) {
            System.out.println("   -> Cap");
        } else { // Si la lista tiene más de 2 elementos, recorremos desde la posición 2 hasta el
                 // final para mostrar cada servicio
            for (int i = 2; i < dades.size(); i++) {
                System.out.println("   -> " + dades.get(i));
            }
        }
    }

    // obtindreReservaPerTipus(),

    public static void obtindreReservaPerTipus() {
        // Pedimos al usuario por el tipo de habitación quiere consultar
        System.out.print("Introdueix el tipus d'habitació: 1(Estàndard), 2(Suite), 3(Deluxe) o 0(Sortir): ");
        int opcioTipus = sc.nextInt();
        sc.nextLine();

        String tipusHabitacio = "";
        switch (opcioTipus) {
            case 1:
                tipusHabitacio = "Estandar";
                break;
            case 2:
                tipusHabitacio = "Suite";
                break;
            case 3:
                tipusHabitacio = "Deluxe";
                break;
            case 0:
                return;
            default:
                System.out.println("Opció no vàlida.");
                return;
        }

        // convertimos las claves del Hashmap a string para poder pasarlas a la función
        // recursiva
        String[] codis = reservas.keySet().toArray(new String[0]);

        System.out.println("\n--- Reserves del tipus " + tipusHabitacio + " ---");

        // Llamamos a la función recursiva pasándole el array de códigos y el tipo
        // buscado
        llistarReservesPerTipus(codis, tipusHabitacio);
    }

    // Función auxiliar recursiva.
    public static void llistarReservesPerTipus(String[] codis, String tipus) {
        // Caso base: si el array está vacío, ya hemos revisado todas las reservas y se
        // para
        if (codis.length == 0) {
            return;
        }

        // miramos el primer elemento del array (posición 0)
        String codiActual = codis[0];
        ArrayList<String> dades = reservas.get(codiActual);

        // Si el tipo de habitación (posición 0 de dades) coincide con el tipo buscado,
        // la mostramos
        if (dades.get(0).equals(tipus)) {
            System.out.println("- Codi de reserva: " + codiActual);
            System.out.println("  Tipus d'habitació: " + dades.get(0));
            System.out.println("  Preu total: " + dades.get(1) + " EUR");
            System.out.println("  Serveis adicionals:");
            if (dades.size() == 2) {
                System.out.println("     -> Cap");
            } else {
                for (int i = 2; i < dades.size(); i++) {
                    System.out.println("     -> " + dades.get(i));
                }
            }
        }

        // Creamos un nuevo array con 1 elemento menos (sin el anterior elemento)
        String[] nouArray = new String[codis.length - 1];
        for (int i = 1; i < codis.length; i++) {
            nouArray[i - 1] = codis[i];
        }

        // Llamamos a esta misma función con el array reducido y así se produce la
        // recursividad hasta que el array esté vacío
        llistarReservesPerTipus(nouArray, tipus);
    }

    // calcularPreuTotal(),
    public static double calcularPreuTotal(String tipusHabitacio, ArrayList<String> serveis) {
        // Tenemos que calcular el precio total de la reserva, sumando el precio de la
        // habitación y el precio de los servicios elegidos, y aplicando el IVA del 21%.
        double total = precioHabitaciones.get(tipusHabitacio); // obtenemos el precio de la habitación según el tipo

        // Recorro la lista de servicios elegidos y sumo el precio de cada uno
        for (int i = 0; i < serveis.size(); i++) {
            String servei = serveis.get(i);
            total = total + precioServicios.get(servei);
        }

        // Aplicamos el 21% de IVA al subtotal (habitación + servicios)
        total = total * (1 + iva);
        return total;
    }

    // generarCodiReserva()

    public static String generarCodiReserva() {
        String codiReserva;
        do {
            // Generar un codi de reserva de 3 dígits (100-999)
            int numAleatori = (int) (Math.random() * 900) + 100;
            codiReserva = String.format("%03d", numAleatori);
        } while (reservas.containsKey(codiReserva)); // He utilizado un bucle do-while para asegurarme de que el código
                                                     // generado no esté ya en uso en el HashMap de reservas.
        // El while comprueba si el código ya existe. Si ya existe, entonces vuelve a
        // hacer el do. En el momento en el que no exista, entonces nos devuelve el
        // código con el return.
        return codiReserva;
    }
}