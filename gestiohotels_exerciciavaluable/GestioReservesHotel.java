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

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in); //creo un scanner para leer los datos introducidos
         //He establecido la disponiblidad inicial de las habitaciones, los precios de las mismas y el precio de los servicios en los HashMaps correspondientes
        inicialitzarPreus();
        capacidadInicialHabitaciones.put("Estandar", estandardCap);
        capacidadInicialHabitaciones.put("Suite", suiteCap);
        capacidadInicialHabitaciones.put("Deluxe", deluxeCap);
        // TODO: bucle amb el menú de 6 opcions fins que l'usuari triï 6 (Sortir)
        System.out.println("TODO: implementa el menú i la resta de funcionalitats");

        inicialitzarPreus();
        mostrarMenu();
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
        System.out.println("3. Consultar disponibilidad");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves por tipu");
        System.out.println("6. Sortir");
    }
   
    //  gestionarOpcio(int),



    //  reservarHabitacio(), 


    //  alliberarHabitacio(),


    //  consultarDisponibilitat(),



    //  obtindreReserva(),


    //  obtindreReservaPerTipus(), 


    //  calcularPreuTotal(),


    //  generarCodiReserva()
}
