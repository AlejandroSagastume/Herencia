public class ItemCuracion extends Item {
    private int cantidadCurada;
    
    public ItemCuracion(String nombre, int cantidad, int cantidadCurada) {
        super(nombre, cantidad);
        this.cantidadCurada = cantidadCurada;
    }
    
    @Override
    public void usar(Combatiente objetivo, BatallaController controller) {
        if (puedeUsarse()) {
            int vidaAnterior = objetivo.getVida();
            objetivo.setVida(objetivo.getVida() + cantidadCurada);
            int vidaCurada = objetivo.getVida() - vidaAnterior;
            
            setCantidad(getCantidad() - 1);
            String accion = objetivo.getNombre() + " usa " + getNombre() + " y recupera " + vidaCurada + " puntos de vida!";
            controller.registrarAccion(accion);
        }
    }
}