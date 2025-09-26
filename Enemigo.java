import java.util.List;

public abstract class Enemigo extends Combatiente {
    protected boolean esJefe;
    
    public Enemigo(String nombre, int vida, int ataque, boolean esJefe) {
        super(nombre, vida, ataque);
        this.esJefe = esJefe;
        
        if (esJefe) {
            setVida((int)(vida * 1.5));
            setAtaque((int)(ataque * 1.3));
        }
    }
    
    public boolean esJefe() { return esJefe; }
    
    public abstract void habilidadEspecial(List<Combatiente> combatientes, BatallaController controller);
    public abstract void habilidadJefe(List<Combatiente> combatientes, BatallaController controller);
    
    @Override
    public void tomarTurno(List<Combatiente> combatientes, BatallaController controller) {
        if (esJefe && Math.random() < 0.15) {
            habilidadJefe(combatientes, controller);
        } else if (Math.random() < 0.4) {
            habilidadEspecial(combatientes, controller);
        } else {
            Combatiente jugador = null;
            for (Combatiente c : combatientes) {
                if (c instanceof Jugador) {
                    jugador = c;
                    break;
                }
            }
            
            if (jugador != null && jugador.estaVivo()) {
                atacar(jugador, controller);
            }
        }
    }
    
    @Override
    public String toString() {
        String tipo = esJefe ? " (JEFE)" : "";
        return super.toString() + tipo;
    }
}