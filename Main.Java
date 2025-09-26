import java.util.List;

/**
 * Clase principal del sistema de batalla RPG
 * Implementa el patrón MVC y maneja el flujo principal del juego
 * ÚNICA clase que puede usar System.out.println
 */
public class Main {
    private BatallaController controller;
    private BatallaView view;
    
    public Main() {
        this.controller = new BatallaController();
        this.view = new BatallaView();
    }
    
    /**
     * Método principal que ejecuta el simulador de batalla
     */
    public void ejecutarSimulador() {
        System.out.println("¡Bienvenido al Sistema de Batalla RPG!");
        
        boolean jugarOtraVez = true;
        
        while (jugarOtraVez) {
            Jugador jugador = crearJugador();
            
            controller.iniciarBatalla();
            controller.agregarJugador(jugador);
            
            System.out.println("\n¡La batalla comienza!");
            
            // Mostrar mensajes de inicio
            for (Combatiente c : controller.getCombatientes()) {
                System.out.println(c.getMensajeInicio());
            }
            
            System.out.print("\nPresiona Enter para continuar...");
            view.esperarEnter();
            
            // Loop principal de batalla
            while (!controller.batallaTerminada()) {
                mostrarEstadoBatalla();
                
                if (controller.getJugador() != null && controller.getJugador().estaVivo()) {
                    manejarTurnoJugador(controller.getJugador());
                }
                
                controller.limpiarMuertos();
                if (controller.batallaTerminada()) break;
                
                // Turnos de enemigos
                for (Enemigo enemigo : controller.getEnemigos()) {
                    if (enemigo.estaVivo()) {
                        enemigo.tomarTurno(controller.getCombatientes(), controller);
                        if (controller.getJugador() != null && !controller.getJugador().estaVivo()) break;
                    }
                }
                
                System.out.print("\nPresiona Enter para continuar...");
                view.esperarEnter();
            }
            
            // Mostrar resultado
            String resultado = controller.determinarGanador();
            System.out.println("\n" + "=".repeat(50));
            System.out.println(resultado);
            System.out.println("=".repeat(50));
            
            // Preguntar si continuar
            System.out.print("\n¿Quieres jugar otra batalla? (s/n): ");
            String respuesta = view.leerRespuestaContinuar();
            jugarOtraVez = respuesta.toLowerCase().startsWith("s");
        }
        
        System.out.println("¡Gracias por jugar!");
    }
    
    private Jugador crearJugador() {
        System.out.println("=== SISTEMA DE BATALLA RPG ===");
        System.out.print("Ingresa el nombre de tu personaje: ");
        String nombre = view.leerNombreJugador();
        
        System.out.println("\nElige tu rol:");
        System.out.println("1. Guerrero (Alta vida y ataque, pocos items)");
        System.out.println("2. Explorador (Vida normal, muchos items)");
        System.out.print("Selecciona (1-2): ");
        
        int opcion = view.leerOpcionRol();
        view.limpiarBuffer();
        
        RolJugador rol = (opcion == 1) ? RolJugador.GUERRERO : RolJugador.EXPLORADOR;
        return new Jugador(nombre, rol);
    }
    
    private void mostrarEstadoBatalla() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("ESTADO DE LA BATALLA");
        System.out.println("=".repeat(50));
        
        for (Combatiente c : controller.getCombatientes()) {
            if (c.estaVivo()) {
                System.out.println(c.toString());
            }
        }
        
        // Mostrar últimas acciones
        List<String> acciones = controller.getRegistroAcciones();
        if (!acciones.isEmpty()) {
            System.out.println("\nÚLTIMAS ACCIONES:");
            System.out.println("-".repeat(30));
            for (String accion : acciones) {
                System.out.println("• " + accion);
            }
        }
        System.out.println();
    }
    
    private void manejarTurnoJugador(Jugador jugador) {
        System.out.println("TURNO DE " + jugador.getNombre().toUpperCase());
        System.out.println("¿Qué deseas hacer?");
        System.out.println("1. Atacar enemigo");
        System.out.println("2. Usar item");
        System.out.println("3. Pasar turno");
        System.out.println("4. Salir de la batalla");
        System.out.print("Selecciona una opción (1-4): ");
        
        int opcion = view.leerOpcionMenu();
        
        switch (opcion) {
            case 1:
                manejarAtaque(jugador);
                break;
            case 2:
                manejarUsoItem(jugador);
                break;
            case 3:
                controller.registrarAccion(jugador.getNombre() + " pasa su turno.");
                break;
            case 4:
                controller.registrarAccion(jugador.getNombre() + " huye de la batalla!");
                jugador.setVida(0);
                break;
            default:
                System.out.println("Opción inválida. Pasando turno...");
                controller.registrarAccion(jugador.getNombre() + " pasa su turno.");
                break;
        }
    }
    
    private void manejarAtaque(Jugador jugador) {
        List<Enemigo> enemigos = controller.getEnemigos();
        if (enemigos.isEmpty()) {
            System.out.println("No hay enemigos para atacar!");
            return;
        }
        
        System.out.println("\nSelecciona un enemigo:");
        for (int i = 0; i < enemigos.size(); i++) {
            System.out.println((i + 1) + ". " + enemigos.get(i));
        }
        
        System.out.print("Enemigo objetivo (1-" + enemigos.size() + "): ");
        int opcion = view.leerSeleccionEnemigo(enemigos.size()) - 1;
        
        if (opcion >= 0 && opcion < enemigos.size()) {
            jugador.atacar(enemigos.get(opcion), controller);
        } else {
            jugador.atacar(enemigos.get(0), controller);
        }
    }
    
    private void manejarUsoItem(Jugador jugador) {
        List<Item> items = jugador.getInventario();
        
        if (items.isEmpty()) {
            System.out.println("No tienes items disponibles!");
            return;
        }
        
        System.out.println("\nTus items:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        
        System.out.print("Selecciona un item (1-" + items.size() + "): ");
        int opcion = view.leerSeleccionItem(items.size()) - 1;
        
        if (opcion >= 0 && opcion < items.size()) {
            Item item = items.get(opcion);
            jugador.usarItem(item, jugador, controller);
        }
    }
    
    /**
     * Método main - Punto de entrada del programa
     */
    public static void main(String[] args) {
        Main juego = new Main();
        juego.ejecutarSimulador();
    }
}