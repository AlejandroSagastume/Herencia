import java.util.List;

public class EnemigoTipoA extends Enemigo {
    
    public EnemigoTipoA(boolean esJefe) {
        super(esJefe ? "Orco Jefe" : "Orco Guerrero", 80, 18, esJefe);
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
            int danio = getAtaque() * 2;
            jugador.setVida(jugador.getVida() - danio);
            String accion = getNombre() + " usa Ataque Brutal contra " + jugador.getNombre() + " por " + danio + " de daño!";
            controller.registrarAccion(accion);
        }
    }
    
    @Override
    public void habilidadJefe(List<Combatiente> combatientes, BatallaController controller) {
        int vidaRecuperada = 25;
        setVida(getVida() + vidaRecuperada);
        String accion = getNombre() + " se regenera y recupera " + vidaRecuperada + " puntos de vida!";
        controller.registrarAccion(accion);
    }
}