import java.util.ArrayList;
import java.util.List;

public class Jugador extends Combatiente {
    private RolJugador rol;
    private List<Item> inventario;
    
    public Jugador(String nombre, RolJugador rol) {
        super(nombre, 
              rol == RolJugador.GUERRERO ? 150 : 100,
              rol == RolJugador.GUERRERO ? 25 : 20);
        
        this.rol = rol;
        this.inventario = new ArrayList<>();
        inicializarInventario();
    }
    
    private void inicializarInventario() {
        if (rol == RolJugador.GUERRERO) {
            inventario.add(new ItemCuracion("Poción de Vida", 2, 50));
            inventario.add(new ItemAtaque("Fuerza de Berserker", 1, 15));
        } else {
            inventario.add(new ItemCuracion("Poción de Vida", 3, 30));
            inventario.add(new ItemCuracion("Hierba Medicinal", 4, 15));
            inventario.add(new ItemAtaque("Veneno de Espada", 2, 10));
            inventario.add(new ItemAtaque("Aceite de Arma", 3, 8));
        }
    }
    
    public RolJugador getRol() { return rol; }
    public List<Item> getInventario() { return inventario; }
    
    public void agregarItem(Item item) {
        inventario.add(item);
    }
    
    public void usarItem(Item item, Combatiente objetivo, BatallaController controller) {
        if (inventario.contains(item) && item.puedeUsarse()) {
            item.usar(objetivo, controller);
            if (!item.puedeUsarse()) {
                inventario.remove(item);
            }
        }
    }
    
    @Override
    public void tomarTurno(List<Combatiente> combatientes, BatallaController controller) {
        // Manejado en Main
    }
    
    @Override
    public String toString() {
        return super.toString() + " [Rol: " + rol + ", Items: " + inventario.size() + "]";
    }
}