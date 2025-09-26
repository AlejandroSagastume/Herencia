import java.util.List;

public abstract class Combatiente {
    private String nombre;
    private int vida;
    private int vidaMaxima;
    private int ataque;
    
    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.ataque = ataque;
    }
    
    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getAtaque() { return ataque; }
    
    public void setVida(int vida) { 
        this.vida = Math.max(0, Math.min(vida, vidaMaxima)); 
    }
    
    public void setAtaque(int ataque) { this.ataque = ataque; }
    
    public String getMensajeInicio() {
        return nombre + " entra en batalla!";
    }
    
    public String getMensajeMuerte() {
        return nombre + " ha sido derrotado!";
    }
    
    public String getMensajeVictoria() {
        return nombre + " es victorioso!";
    }
    
    public abstract void tomarTurno(List<Combatiente> combatientes, BatallaController controller);
    
    public void atacar(Combatiente objetivo, BatallaController controller) {
        int danio = this.ataque;
        objetivo.setVida(objetivo.getVida() - danio);
        String accion = nombre + " ataca a " + objetivo.getNombre() + " por " + danio + " de daño!";
        controller.registrarAccion(accion);
    }
    
    public boolean estaVivo() {
        return vida > 0;
    }
    
    public void morir() {}
    public void ganar() {}
    
    @Override
    public String toString() {
        return nombre + " [Vida: " + vida + "/" + vidaMaxima + ", Ataque: " + ataque + "]";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Combatiente that = (Combatiente) obj;
        return nombre.equals(that.nombre);
    }
    
    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}