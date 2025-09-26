import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BatallaController {
    private List<Combatiente> combatientes;
    private List<String> registroAcciones;
    private Random random;
    
    public BatallaController() {
        this.combatientes = new ArrayList<>();
        this.registroAcciones = new ArrayList<>();
        this.random = new Random();
    }
    
    public List<Combatiente> getCombatientes() { return combatientes; }
    public List<String> getRegistroAcciones() { return registroAcciones; }
    
    public void iniciarBatalla() {
        combatientes.clear();
        registroAcciones.clear();
        
        int numEnemigos = random.nextInt(3) + 1;
        
        for (int i = 0; i < numEnemigos; i++) {
            boolean esJefe = random.nextDouble() < 0.3;
            Enemigo enemigo;
            
            if (random.nextBoolean()) {
                enemigo = new EnemigoTipoA(esJefe);
            } else {
                enemigo = new EnemigoTipoB(esJefe);
            }
            
            combatientes.add(enemigo);
        }
    }
    
    public void agregarJugador(Jugador jugador) {
        combatientes.add(0, jugador);
    }
    
    public void registrarAccion(String accion) {
        registroAcciones.add(accion);
        if (registroAcciones.size() > 3) {
            registroAcciones.remove(0);
        }
    }
    
    public boolean batallaTerminada() {
        Jugador jugador = getJugador();
        List<Enemigo> enemigos = getEnemigos();
        
        return jugador == null || !jugador.estaVivo() || 
               enemigos.isEmpty() || !hayEnemigosVivos(enemigos);
    }
    
    private boolean hayEnemigosVivos(List<Enemigo> enemigos) {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) return true;
        }
        return false;
    }
    
    public String determinarGanador() {
        Jugador jugador = getJugador();
        
        if (jugador != null && jugador.estaVivo()) {
            return "¡Victoria! " + jugador.getNombre() + " ha ganado la batalla!";
        } else {
            return "¡Derrota! Los enemigos han vencido...";
        }
    }
    
    public Jugador getJugador() {
        for (Combatiente c : combatientes) {
            if (c instanceof Jugador) {
                return (Jugador) c;
            }
        }
        return null;
    }
    
    public List<Enemigo> getEnemigos() {
        List<Enemigo> enemigos = new ArrayList<>();
        for (Combatiente c : combatientes) {
            if (c instanceof Enemigo && c.estaVivo()) {
                enemigos.add((Enemigo) c);
            }
        }
        return enemigos;
    }
    
    public void limpiarMuertos() {
        List<Combatiente> aEliminar = new ArrayList<>();
        
        for (Combatiente c : combatientes) {
            if (!c.estaVivo() && c instanceof Enemigo) {
                aEliminar.add(c);
            }
        }
        
        combatientes.removeAll(aEliminar);
    }
}