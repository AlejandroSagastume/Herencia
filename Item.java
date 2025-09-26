public abstract class Item {
    private String nombre;
    private int cantidad;
    
    public Item(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }
    
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    
    public void setCantidad(int cantidad) { 
        this.cantidad = Math.max(0, cantidad); 
    }
    
    public abstract void usar(Combatiente objetivo, BatallaController controller);
    
    public boolean puedeUsarse() {
        return cantidad > 0;
    }
    
    @Override
    public String toString() {
        return nombre + " (x" + cantidad + ")";
    }
}