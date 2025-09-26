public class ItemAtaque extends Item {
    private int incrementoAtaque;
    
    public ItemAtaque(String nombre, int cantidad, int incrementoAtaque) {
        super(nombre, cantidad);
        this.incrementoAtaque = incrementoAtaque;
    }
    
    @Override
    public void usar(Combatiente objetivo, BatallaController controller) {
        if (puedeUsarse()) {
            objetivo.setAtaque(objetivo.getAtaque() + incrementoAtaque);
            setCantidad(getCantidad() - 1);
            String accion = objetivo.getNombre() + " usa " + getNombre() + " y aumenta su ataque en " + incrementoAtaque + "!";
            controller.registrarAccion(accion);
        }
    }
}