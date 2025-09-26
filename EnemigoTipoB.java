import java.util.List;

public class EnemigoTipoB extends Enemigo {
    
    public EnemigoTipoB(boolean esJefe) {
        super(esJefe ? "Archimago Oscuro" : "Mago Sombra", 60, 22, esJefe);
    }
    
    @Override
    public void habilidadEspecial(List<Combatiente> combatientes, BatallaController controller) {
        Combatiente jugador = null;
        for (Combatiente c : combatientes) {
            if (c instanceof Jugador) {
                jugador = c;
                break;
            }
        }
        
        if (jugador != null && jugador.estaVivo()) {
            int vidaDrenada = 15;
            jugador.setVida(jugador.getVida() - vidaDrenada);
            setVida(getVida() + vidaDrenada);
            String accion = getNombre() + " drena " + vidaDrenada + " puntos de vida de " + jugador.getNombre() + "!";
            controller.registrarAccion(accion);
        }
    }
    
    @Override
    public void habilidadJefe(List<Combatiente> combatientes, BatallaController controller) {
        Combatiente jugador = null;
        for (Combatiente c : combatientes) {
            if (c instanceof Jugador) {
                jugador = c;
                break;
            }
        }
        
        if (jugador != null && jugador.estaVivo()) {
            int reduccionAtaque = 8;
            jugador.setAtaque(Math.max(5, jugador.getAtaque() - reduccionAtaque));
            String accion = getNombre() + " maldice a " + jugador.getNombre() + " reduciendo su ataque en " + reduccionAtaque + "!";
            controller.registrarAccion(accion);
        }
    }
}