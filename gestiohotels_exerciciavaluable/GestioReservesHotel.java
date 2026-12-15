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
    //  - Capacitat inicial: Estàndard = 30, Suite = 20, Deluxe = 10
    //  - IVA = 21 (%)

    static final int estandardCap = 30;
    static final int suiteCap = 20;
    static final int deluxeCap = 10;
    static final double iva = 0.21;

    // TODO: estructures de dades (HashMap, ArrayList...) per a
    //  - Preus habitacions: Estàndard 50€, Suite 100€, Deluxe 150€
    static HashMap<String, Double> precioHabitaciones = new HashMap<>();
    //  - Preus serveis: Esmorzar 10€, Gimnàs 15€, Spa 20€, Piscina 25€
    static HashMap<String, Double> precioServicios = new HashMap<>();
    //  - Disponibilitat per tipus d'habitació 
    static HashMap<String, Integer> disponibilidadTiposHabitaciones = new HashMap<>();
    //  - Reserves (clau = codi de reserva de 3 dígits) se guarda un array list con datos de la reserva (tipo de habitación,servicios (no pueden repetirse) y precio total (calcularlo) dies, preu total)
    static HashMap<String, ArrayList<String>> reservas = new HashMap<>();
    //  -Capacidad inicial de las habitaciones según su tipo (consulta)
    static HashMap<String, Integer> capacidadInicialHabitaciones = new HashMap<>();

    static Scanner sc = new Scanner(System.in); //creo un scanner para leer los datos introducidos. Lo he sacado fuera del main para poder usarlo en otros métodos y le he añadido static.

    public static void main(String[] args) {
         
         //He establecido la disponiblidad inicial de las habitaciones, los precios de las mismas y el precio de los servicios en los HashMaps correspondientes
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
            sc.nextLine(); //Neteja buffer
            gestionarOpcio(opcio);
        } while (opcio != 6);
        sc.close();
    }


    
    // TODO: implementa, com a mínim, aquestes funcions:

    //  inicialitzarPreus()

        public static void inicialitzarPreus() {
        precioHabitaciones.put("Estandar", 50.0);
        precioHabitaciones.put("Suite", 100.0);
        precioHabitaciones.put("Deluxe", 150.0);
        precioServicios.put("Esmorzar", 10.0);
        precioServicios.put("Gimnàs", 15.0);
        precioServicios.put("Spa", 20.0);
        precioServicios.put("Piscina", 25.0);
    }
    //  mostrarMenu(),

   public static void mostrarMenu() {
        System.out.println("=====Gestió de reserves de l'hotel=====");
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Alliberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
    }
   
    //  gestionarOpcio(int),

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

    //  reservarHabitacio(), 
    public static void reservarHabitacio() {

    }

    //  alliberarHabitacio(),
    public static void alliberarHabitacio() {

    }

    //  consultarDisponibilitat(),
  public static void consultarDisponibilitat() {
    String[] tipusHabitacions = {"Estandar", "Suite", "Deluxe"}; // Array con el tipo de habitaciones
    System.out.println("\n--- Disponibilitat d'habitacions ---");

    for (int i = 0; i < tipusHabitacions.length; i++) { // este bucle recorre el array de los tipos de habitaciones y obtiene la disponibilidad y la capacidad de cada una (a partir de los hashmap)
        String tipus = tipusHabitacions[i];
        int lliures = disponibilidadTiposHabitaciones.get(tipus);
        int ocupades = capacidadInicialHabitaciones.get(tipus) - lliures;
        System.out.println(tipus + ": " + lliures + " lliures, " + ocupades + " ocupades");
    }
}


    //  obtindreReserva(),
    public static void obtindreReserva() {

    }

    //  obtindreReservaPerTipus(), 

    public static void obtindreReservaPerTipus() {

    }
    //  calcularPreuTotal(),
    public static double calcularPreuTotal() {
        double total = 0.0;
        //Por escribir la lógica para calcular el precio total de la reserva, incluyendo el precio de la habitación, los servicios seleccionados y aplicando el IVA correspondiente.
        return total;
    }

    //  generarCodiReserva()

    public static String generarCodiReserva() {
    String codiReserva;
    do {
        // Generar un codi de reserva de 3 dígits (100-999)
        int numAleatori = (int) (Math.random() * 900) + 100;
        codiReserva = String.format("%03d", numAleatori);
    } while (reservas.containsKey(codiReserva)); // He utilizado un bucle do-while para asegurarme de que el código generado no esté ya en uso en el HashMap de reservas. 
    // El while comprueba si el código ya existe. Si ya existe, entonces vuelve a hacer el do. En el momento en el que no exista, entonces nos devuelve el código con el return.
    return codiReserva;
}  
}